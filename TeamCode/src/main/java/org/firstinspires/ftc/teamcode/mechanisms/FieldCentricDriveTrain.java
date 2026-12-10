package org.firstinspires.ftc.teamcode.mechanisms;

import static com.pedropathing.ivy.commands.Commands.waitMs;

import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.ivy.Command;
import com.pedropathing.follower.Follower;
import org.firstinspires.ftc.teamcode.pedro.Constants;

import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.Gamepad;

import com.qualcomm.robotcore.hardware.HardwareMap;
import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.robot.Mechanism;
import dev.nextftc.robot.drive.DriveCommands;

public class FieldCentricDriveTrain implements Mechanism {
    public final NextMotor frontLeft = new NextMotor("frontLeft");
    public final NextMotor frontRight = new NextMotor("frontRight");
    public final NextMotor backLeft = new NextMotor("backLeft");
    public final NextMotor backRight = new NextMotor("backRight");
    private Follower follower;


    public void startDrive(Gamepad gamepad, HardwareMap hardwareMap) {
        follower = Constants.create(hardwareMap);
        follower.setPose(new Pose(0, 0, 0));
        infinite(() -> {
            DrivePowers input = new DrivePowers(
                    -gamepad.left_stick_y,   // forward +
                    -gamepad.left_stick_x,   // strafe: Pedro +y is LEFT
                    -gamepad.right_stick_x); // turn: Pedro + is CCW
            follower.manual(ManualDrive.fieldCentric(input, follower.pose().heading()));
        }).schedule();

//        follower = Constants.create(hardwareMap);
//        frontLeft.setDirection(NextMotor.Direction.REVERSE);
//        frontRight.setDirection(NextMotor.Direction.FORWARD);
//        backLeft.setDirection(NextMotor.Direction.REVERSE);
//        backRight.setDirection(NextMotor.Direction.FORWARD);
//        frontLeft.setZeroPowerBehavior(NextMotor.ZeroPowerBehavior.BRAKE);
//        frontRight.setZeroPowerBehavior(NextMotor.ZeroPowerBehavior.BRAKE);
//        backLeft.setZeroPowerBehavior(NextMotor.ZeroPowerBehavior.BRAKE);
//        backRight.setZeroPowerBehavior(NextMotor.ZeroPowerBehavior.BRAKE);
//        DriveCommands.mecanumDriveFieldCentric(
//                frontLeft,
//                frontRight,
//                backLeft,
//                backRight,
//                gamepad,
//                () -> follower.pose().heading()
//        ).schedule();
    }

//    public Command moveForward(double time, double throttle) {
//        return instant(() -> {
//            // Match the motor directions used in teleop.
//            frontLeft.setDirection(NextMotor.Direction.REVERSE);
//            frontRight.setDirection(NextMotor.Direction.FORWARD);
//            backLeft.setDirection(NextMotor.Direction.REVERSE);
//            backRight.setDirection(NextMotor.Direction.FORWARD);
//        }).then(
//                waitMs(time)
//                        .setExecute(() -> {
//                            frontLeft.setThrottle(throttle);
//                            frontRight.setThrottle(throttle);
//                            backLeft.setThrottle(throttle);
//                            backRight.setThrottle(throttle);
//                        })
//                        .setEnd(condition -> {
//                            frontLeft.setThrottle(0);
//                            frontRight.setThrottle(0);
//                            backLeft.setThrottle(0);
//                            backRight.setThrottle(0);
//                        })
//        );
//    }

    public void periodic(){
        if (follower != null){
            follower.update();
        }

    }

    public Command resetHeading(){
        return instant( () -> follower.setHeading(0));
    }

    public double headingDeg() { return Math.toDegrees(follower.pose().heading()); }

    public void stopDrive() {
        follower = null;   // periodic() stops calling update()
    }
}
