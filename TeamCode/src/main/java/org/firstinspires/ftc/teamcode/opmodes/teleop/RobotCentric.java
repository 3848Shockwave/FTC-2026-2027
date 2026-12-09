//package org.firstinspires.ftc.teamcode.opmodes.teleop;
//
//import org.firstinspires.ftc.teamcode.RobotCentricRobot;
//
//import dev.nextftc.robot.opmode.NextOpMode;
//import dev.nextftc.robot.opmode.NextTeleop;
//import dev.nextftc.robot.triggers.CommandGamepad;
//
//@NextTeleop(name = "LM 1 RobotCentric", group = "TeleOp")
//public class RobotCentric extends NextOpMode {
//    private final RobotCentricRobot robot;
//    CommandGamepad driver = new CommandGamepad(gamepad1);
//
//
//    public RobotCentric(RobotCentricRobot robot) {
//        super(robot);
//        this.robot = robot;
//        driver.leftTrigger().isOver(0.5).onTrue(robot.intake.start());
//        driver.leftTrigger().isOver(0.5).onFalse(robot.intake.stop());
////        driver.leftBumper().onTrue(robot.pollenShooter.startVel(900));
////        driver.leftBumper().onFalse(robot.pollenShooter.stop());
//
////        driver.circle().onTrue(robot.intake.start());
////        driver.circle().onFalse(robot.intake.stop());
//
//        driver.rightTrigger().isOver(0.5).onTrue(robot.pollenShooter.start());
//        driver.rightTrigger().isOver(0.5).onFalse(robot.pollenShooter.stop());
//
//        driver.cross().onTrue(robot.pollenShooter.armUp(0.75));
//        driver.square().onTrue(robot.pollenShooter.armDown(0.65));
//    }
//
//    @Override
//    public void start() {
//        robot.drivetrain.startDrive(gamepad1);
//    }
//}
