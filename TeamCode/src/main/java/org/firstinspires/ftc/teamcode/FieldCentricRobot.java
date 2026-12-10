package org.firstinspires.ftc.teamcode;

import org.firstinspires.ftc.teamcode.mechanisms.Drivetrain;
import org.firstinspires.ftc.teamcode.mechanisms.FieldCentricDriveTrain;
import org.firstinspires.ftc.teamcode.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.PollenShooter;

import java.util.Set;

import dev.nextftc.robot.Mechanism;
import dev.nextftc.robot.NextRobot;

public class FieldCentricRobot implements NextRobot {
    public FieldCentricDriveTrain drivetrain = new FieldCentricDriveTrain();
    public Drivetrain robotCentricDrivetrain = new Drivetrain(); //backup
    public Intake intake = new Intake();

    public PollenShooter pollenShooter = new PollenShooter();

    @Override
    public Set<Mechanism> getMechanisms() {
        return Set.of(drivetrain, robotCentricDrivetrain, intake, pollenShooter);
    }


}
