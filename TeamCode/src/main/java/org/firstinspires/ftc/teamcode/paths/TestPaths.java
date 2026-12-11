package org.firstinspires.ftc.teamcode.paths;

import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class TestPaths {
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(10.75, 109.75, 0);
    private final Pose moveForward = poseFactory.of(31.75, 109.75, 0);
    private final Pose moveBackStart = poseFactory.of(31.75, 109.75, 0);
    private final Pose moveBack = poseFactory.of(7.75, 100.75, 0);

    public Path moveForward() {
        return Paths.line(start, moveForward).linear(start, moveForward);
    }

    public Path moveBack() {
        return Paths.line(moveBackStart, moveBack).linear(moveBackStart, moveBack);
    }
}
