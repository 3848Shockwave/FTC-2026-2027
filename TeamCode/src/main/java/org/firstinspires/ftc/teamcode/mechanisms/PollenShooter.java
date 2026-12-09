package org.firstinspires.ftc.teamcode.mechanisms;


import static dev.nextftc.units.Units.DegreesPerSecond;
import static dev.nextftc.units.Units.Radians;
import static dev.nextftc.units.Units.RotationsPerMinute;

import com.pedropathing.ivy.Command;

import dev.nextftc.hardware.actuators.NextCRServo;
import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.hardware.actuators.NextServo;
import dev.nextftc.robot.Mechanism;
import dev.nextftc.robot.Telemetry;
import dev.nextftc.units.measuretypes.Angle;

public class PollenShooter implements Mechanism {

    private static final Angle ANGLE_PER_TICK = Radians.of(2*6.25 * Math.PI / 145.1);  // 1150 RPM goBILDA

    NextMotor motor = new NextMotor("pollenMotor", ANGLE_PER_TICK);
    NextServo arm = new NextServo("pollenArm");


    public Command start() {
        motor.setDirection(NextMotor.Direction.REVERSE);

        return infinite(() -> motor.setThrottle(0.65));
    }

    public Command stop() {
        return instant(() -> motor.setThrottle(0.0));
    }

    public Command armUp(double pos){
        return infinite(() -> arm.setPosition(pos));
    }

    public Command armDown(double pos){
        return infinite(() -> arm.setPosition(pos));
    }

    public Command startVel(double rpm) {
        motor.getVelocityConstants().withP(1.0);
        motor.setDirection(NextMotor.Direction.REVERSE);
        return infinite(() -> motor.setVelocitySetpoint(RotationsPerMinute.of(rpm)));
    }

    @Override
    public void periodic() {
        Mechanism.super.periodic();
        Telemetry.log("Shooter power:", motor.getThrottle());
        Telemetry.log("Encoder velocity:", motor.getEncoderVelocity().into(RotationsPerMinute));
    }
}
