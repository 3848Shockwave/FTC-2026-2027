package org.firstinspires.ftc.teamcode.mechanisms;

import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;

import static com.pedropathing.ivy.commands.Commands.waitMs;
import static dev.nextftc.units.Units.Radians;
import static dev.nextftc.units.Units.RotationsPerMinute;

import com.pedropathing.ivy.Command;

import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.hardware.actuators.NextServo;
import dev.nextftc.robot.Mechanism;
import dev.nextftc.telemetry.Telemetry;
import dev.nextftc.units.measuretypes.Angle;

@Configurable
public class PollenShooter implements Mechanism {

    private static final Angle ANGLE_PER_TICK = Radians.of(2 * 6.25 * Math.PI / 145.1);  // 1150 RPM goBILDA

    NextMotor motor = new NextMotor("pollenMotor", ANGLE_PER_TICK);
    NextServo arm = new NextServo("pollenArm");


    //TUNE THIS THROTTLE VALUE FOR LAUNCH VELOCITY
    public double launchVelocity = 0.65;


    //TUNE THESE FOR ARM UP, DOWN, AND TIMING
    public double armUpPosition = 0.75;
    public double armDownPosition = 0.65;
    public double armWaitTime = 150; //this is in milliseconds

    //PID constants
    public static double kV =  0.000127;
    public static double kS = 0.9;
    public static double kP = 0.0004;
    public static double targetRPM = 4275;

    private final TelemetryManager panels = PanelsTelemetry.INSTANCE.getTelemetry();

    public Command start() {

        motor.setDirection(NextMotor.Direction.REVERSE);
        motor.setZeroPowerBehavior(NextMotor.ZeroPowerBehavior.FLOAT);

        return infinite(() -> motor.setThrottle(launchVelocity));
    }

    public Command stop() {

        return instant(() -> motor.setThrottle(0.0));
    }

    public Command armUp() {

        return instant(() -> arm.setPosition(armUpPosition));
    }

    public Command armDown() {
        return instant(() -> arm.setPosition(armDownPosition));
    }

    public Command startVel() {
        motor.setDirection(NextMotor.Direction.REVERSE);
        return infinite(() ->
                motor.setVelocitySetpoint(RotationsPerMinute.of(targetRPM)))
                .setEnd(interrupted -> motor.setThrottle(0.0));
    }

    public Command shootSingleBall() {
        // this raises then lowers the arm with a small delay in between to shoot the ball.
        return armUp().then(waitMs(armWaitTime)).then(armDown());
    }

    @Override
    public void periodic() {
        Mechanism.super.periodic();

        motor.getVelocityConstants().setKP(kP);
        motor.getVelocityConstants().setKV(kV);
        motor.getVelocityConstants().setKS(kS);

        double rpm = motor.getEncoderVelocity().into(RotationsPerMinute);

        panels.addData("Target RPM:", targetRPM);
        panels.addData("Measured RPM", rpm);
        panels.addData("Power", motor.getThrottle());
        panels.update();
    }
}
