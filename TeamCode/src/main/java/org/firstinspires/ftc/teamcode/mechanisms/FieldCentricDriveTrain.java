package org.firstinspires.ftc.teamcode.mechanisms;

import static com.pedropathing.ivy.commands.Commands.waitMs;

import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.ivy.Command;
import com.pedropathing.follower.Follower;

import com.pedropathing.ivy.pedro.PedroCommands;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.hardware.Gamepad;

import dev.nextftc.robot.Mechanism;
import dev.nextftc.v2.pedro.PedroMechanism;

public class FieldCentricDriveTrain implements Mechanism {

    private final PedroMechanism pedro;
    private boolean active = false;

    public FieldCentricDriveTrain(PedroMechanism pedro) {
        this.pedro = pedro;
    }

    public Follower follower(){
        return pedro.follower();
    }


    public void startDrive(Gamepad gamepad) {
        follower().setPose(new Pose(0, 0, 0));
        active = true;
        infinite(() -> {
            DrivePowers input = new DrivePowers(
                    -gamepad.left_stick_y,   // forward +
                    -gamepad.left_stick_x,   // strafe: Pedro +y is LEFT
                    -gamepad.right_stick_x); // turn: Pedro + is CCW
            follower().manual(ManualDrive.fieldCentric(input, follower().pose().heading()));
        }).schedule();
    }

    public void startAuto(Pose startPose){
        active = true;
        follower().setPose(startPose);
    }


    @Override
    public void periodic(){
        if (active){
            pedro.periodic();
        }

    }

    public Command followPath(Path path){
        return PedroCommands.follow(follower(), path).requiring(this);
    }


    public Command resetHeading(){
        return instant( () -> follower().setHeading(0));
    }

    public double headingDeg() { return Math.toDegrees(follower().pose().heading()); }

    public void stopDrive() {
        active = false;
    }
}
