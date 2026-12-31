package org.firstinspires.ftc.teamcode.opModes.autos;


import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.parallel;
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

@NextAutonomous(name = "blue Shoot Leave")
public class blueShootLeave extends NextOpMode {
    private final robot robot;

    public blueShootLeave(robot robot) {
        super (robot);
        this.robot = robot;
        robot.pedro.follower().setPose(start);
    }

    // Copy all poses from pedro pathing vizualizer
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(85.7852, 132.6489, 270);
    private final Pose path1 = poseFactory.of(132.095, 132.4958, 270);

    private Path path1() {
        return Paths.line(start, path1).constant(path1);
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
