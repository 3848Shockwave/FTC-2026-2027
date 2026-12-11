package org.firstinspires.ftc.teamcode.opmodes.teleop;

import org.firstinspires.ftc.teamcode.Robot;

import dev.nextftc.robot.opmode.NextOpMode;
import dev.nextftc.robot.opmode.NextTeleop;
import dev.nextftc.robot.triggers.CommandGamepad;

@NextTeleop(name = "LM 2 FieldCentric", group = "TeleOp")
public class FieldCentric extends NextOpMode {
    private final Robot robot;
    CommandGamepad driver = new CommandGamepad(gamepad1);


    public FieldCentric(Robot robot) {
        super(robot);
        this.robot = robot;
        driver.leftTrigger().isOver(0.5).onTrue(robot.intake.start());
        driver.leftTrigger().isOver(0.5).onFalse(robot.intake.stop());
//        driver.leftBumper().onTrue(robot.pollenShooter.startVel(900));
//        driver.leftBumper().onFalse(robot.pollenShooter.stop());

//        driver.circle().onTrue(robot.intake.start());
//        driver.circle().onFalse(robot.intake.stop());

        driver.rightTrigger().isOver(0.5).onTrue(robot.pollenShooter.start());
        driver.rightTrigger().isOver(0.5).onFalse(robot.pollenShooter.stop());

        //TUNE THESE FOR MANUAL ARM UP/DOWN
        driver.cross().onTrue(robot.pollenShooter.armUp());
        driver.square().onTrue(robot.pollenShooter.armDown());
        driver.dpadDown().onTrue(robot.drivetrain.resetHeading());

        driver.circle().onTrue(robot.pollenShooter.shootSingleBall());
    }

    @Override
    public void start() {
        robot.drivetrain.startDrive(gamepad1);
    }

    @Override
    public void periodic(){
        telemetry.addData("Heading", robot.drivetrain.headingDeg());
    }

    @Override
    public void end(){
        robot.drivetrain.stopDrive();
    }

}
