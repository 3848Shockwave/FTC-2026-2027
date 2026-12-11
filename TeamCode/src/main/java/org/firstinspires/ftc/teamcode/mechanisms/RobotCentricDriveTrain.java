package org.firstinspires.ftc.teamcode.mechanisms;

import static com.pedropathing.ivy.commands.Commands.waitMs;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.Gamepad;

import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.robot.Mechanism;
import dev.nextftc.robot.drive.DriveCommands;

public class RobotCentricDriveTrain implements Mechanism {
    public final NextMotor frontLeft = new NextMotor("frontLeft");
    public final NextMotor frontRight = new NextMotor("frontRight");
    public final NextMotor backLeft = new NextMotor("backLeft");
    public final NextMotor backRight = new NextMotor("backRight");

    public void startDrive(Gamepad gamepad) {
        frontLeft.setDirection(NextMotor.Direction.REVERSE);
        frontRight.setDirection(NextMotor.Direction.FORWARD);
        backLeft.setDirection(NextMotor.Direction.REVERSE);
        backRight.setDirection(NextMotor.Direction.FORWARD);
        frontLeft.setZeroPowerBehavior(NextMotor.ZeroPowerBehavior.BRAKE);
        frontRight.setZeroPowerBehavior(NextMotor.ZeroPowerBehavior.BRAKE);
        backLeft.setZeroPowerBehavior(NextMotor.ZeroPowerBehavior.BRAKE);
        backRight.setZeroPowerBehavior(NextMotor.ZeroPowerBehavior.BRAKE);
        DriveCommands.mecanumDrive(frontLeft, frontRight, backLeft, backRight, gamepad).schedule();
    }

    public Command moveForward(double time, double throttle) {

        return instant(() -> {
            // Match the motor directions used in teleop.
            frontLeft.setDirection(NextMotor.Direction.REVERSE);
            frontRight.setDirection(NextMotor.Direction.FORWARD);
            backLeft.setDirection(NextMotor.Direction.REVERSE);
            backRight.setDirection(NextMotor.Direction.FORWARD);
            frontLeft.setZeroPowerBehavior(NextMotor.ZeroPowerBehavior.BRAKE);
            frontRight.setZeroPowerBehavior(NextMotor.ZeroPowerBehavior.BRAKE);
            backLeft.setZeroPowerBehavior(NextMotor.ZeroPowerBehavior.BRAKE);
            backRight.setZeroPowerBehavior(NextMotor.ZeroPowerBehavior.BRAKE);
        }).then(
                waitMs(time)
                        .setExecute(() -> {
                            frontLeft.setThrottle(throttle);
                            frontRight.setThrottle(throttle);
                            backLeft.setThrottle(throttle);
                            backRight.setThrottle(throttle);
                        })
                        .setEnd(condition -> {
                            frontLeft.setThrottle(0);
                            frontRight.setThrottle(0);
                            backLeft.setThrottle(0);
                            backRight.setThrottle(0);
                        })
        );
    }
}
