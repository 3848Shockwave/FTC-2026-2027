package org.firstinspires.ftc.teamcode.opmodes.auto;


import dev.nextftc.robot.opmode.NextAutonomous;
import dev.nextftc.robot.opmode.NextOpMode;
import org.firstinspires.ftc.teamcode.Robot;

@NextAutonomous(name = "LM1 MoveForward", group = "Autonomous")
public class MoveForward extends NextOpMode {

    private final Robot robot;

    public MoveForward(Robot robot) {
        super(robot);
        this.robot = robot;
    }

    @Override
    public void start() {
        robot.drivetrain.stopDrive();
        robot.robotCentricDrivetrain.moveForward(750, 0.5).schedule();
    }
}
