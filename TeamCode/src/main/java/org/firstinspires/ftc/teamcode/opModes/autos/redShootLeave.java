package org.firstinspires.ftc.teamcode.opModes.autos;


import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

import org.firstinspires.ftc.teamcode.robot;

import dev.nextftc.robot.opmode.NextAutonomous;
import dev.nextftc.robot.opmode.NextOpMode;

@NextAutonomous(name = "Red Shoot Leave")
public class redShootLeave extends NextOpMode {
    private final robot robot;

    public redShootLeave(robot robot) {
        super (robot);
        this.robot = robot;
        robot.pedro.follower().setPose(start);
    }

    // Copy all poses from pedro pathing vizualizer
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(56, 8, 90);
    private final Pose path1 = poseFactory.of(6.63, 7.4389, 90);

    private Path path1() {
        return Paths.line(start, path1).linear(start, path1);
    }

    @Override
    public void start() {
        Command auto = sequential(
                robot.SITGroup.ShootSeq(),
                robot.SITGroup.StopShoot(),
                follow(robot.pedro.follower(), path1())
        );
        auto.schedule();
    }
}
