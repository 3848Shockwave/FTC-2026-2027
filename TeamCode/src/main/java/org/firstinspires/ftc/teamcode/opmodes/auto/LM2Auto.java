package org.firstinspires.ftc.teamcode.opmodes.auto;


import com.pedropathing.math.Pose;

import dev.nextftc.robot.opmode.NextAutonomous;
import dev.nextftc.robot.opmode.NextOpMode;
import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.paths.TestPaths;

@NextAutonomous(name = "LM2 Auto", group = "Autonomous")
public class LM2Auto extends NextOpMode {

    private final Robot robot;
    private final TestPaths paths = new TestPaths();

    public LM2Auto(Robot robot) {
        super(robot);
        this.robot = robot;
        robot.drivetrain.startAuto(new Pose(10.75, 109.75, 0));
    }

    @Override
    public void start(){
        robot.drivetrain.followPath(paths.moveForward())
                .then(robot.drivetrain.followPath(paths.moveBack()))
                .schedule();
    }

    @Override
    public void periodic() {
        Pose p = robot.drivetrain.follower().pose();
        telemetry.addData("X", p.x());
        telemetry.addData("Y", p.y());
        telemetry.addData("Heading", Math.toDegrees(p.heading()));
    }

    @Override
    public void end() {
        robot.drivetrain.stopDrive();
    }
}

