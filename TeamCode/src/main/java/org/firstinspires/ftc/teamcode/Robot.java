package org.firstinspires.ftc.teamcode;

import org.firstinspires.ftc.teamcode.mechanisms.RobotCentricDriveTrain;
import org.firstinspires.ftc.teamcode.mechanisms.FieldCentricDriveTrain;
import org.firstinspires.ftc.teamcode.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.PollenShooter;
import org.firstinspires.ftc.teamcode.pedro.Constants;

import java.util.Set;

import dev.nextftc.robot.Mechanism;
import dev.nextftc.robot.NextRobot;
import dev.nextftc.v2.pedro.PedroMechanism;

public class Robot implements NextRobot {
    PedroMechanism pedro = new PedroMechanism(Constants::create);

    public FieldCentricDriveTrain drivetrain = new FieldCentricDriveTrain(pedro);
    public RobotCentricDriveTrain robotCentricDrivetrain = new RobotCentricDriveTrain(); //backup
    public Intake intake = new Intake();

    public PollenShooter pollenShooter = new PollenShooter();

    @Override
    public Set<Mechanism> getMechanisms() {
        return Set.of(drivetrain, robotCentricDrivetrain, intake, pollenShooter);
    }


}
