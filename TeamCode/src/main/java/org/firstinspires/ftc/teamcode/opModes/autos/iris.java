package org.firstinspires.ftc.teamcode.opModes.autos;

import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.ivy.Command;

import dev.nextftc.robot.opmode.NextAutonomous;

@NextAutonomous(name = "tip2")

public class tip2 extend NextOpMode{

    private final robot robot;

    public tip2 (robot robot){
        super (robot);
        this.robot = robot;
    }

 import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

    public class Paths {

        private final PoseFactory poseFactory = PoseFactory.degrees();

        private final Pose start = poseFactory.of(59.0226, 9.4572, 90);
        private final Pose path1 = poseFactory.of(57.7316, 115.9667, 90);
        private final Pose point2 = poseFactory.of(46.6706, 133.305, 90.4096);
        private final Pose point2Control1 = poseFactory.of(46.7743, 118.8056, 0);
        private final Pose point3 = poseFactory.of(46.5913, 122.2113, 89.5906);
        private final Pose point4Start = poseFactory.of(46.5913, 122.2113, 0);
        private final Pose point4 = poseFactory.of(57.6913, 127.9291, 270);
        private final Pose point5 = poseFactory.of(8.1847, 46.2956, -179.6474);
        private final Pose point5Control1 = poseFactory.of(18.2213, 104.6391, 0);
        private final Pose point5Control2 = poseFactory.of(42.8279, 46.5088, 0);
        private final Pose point6Start = poseFactory.of(8.1847, 46.2956, 180);
        private final Pose point6 = poseFactory.of(58.5693, 11.5713, 90);
        private final Pose point7 = poseFactory.of(14.9223, 90.6066, 93.1639);
        private final Pose point7Control1 = poseFactory.of(18.4027, 27.6426, 0);

        public Path path1() {
            return Paths.line(start, path1).linear(start, path1);
        }

        public Path path2() {
            return Paths.curve(path1, point2Control1, point2).tangent();
        }

        public Path path3() {
            return Paths.line(point2, point3).reverseTangent();
        }

        public Path path4() {
            return Paths.line(point4Start, point4).linear(point4Start, point4);
        }

        public Path path5() {
            return Paths.curve(point4, point5Control1, point5Control2, point5).tangent();
        }

        public Path path6() {
            return Paths.line(point6Start, point6).linear(point6Start, point6);
        }

        public Path path7() {
            return Paths.curve(point6, point7Control1, point7).tangent();
        }
    }


    @Override
    public void start() {

        Command auto = sequential(
                robot.shooter.shoot(),
                waitMs(1400),
                robot.shooter.stop(),
                follow(robot.pedro.follower(), path1()),
                follow(robot.pedro.follower(), path2()),
                robot.intake.intake(),
                waitMs(1250),
                robot.intake.stop(),
                follow(robot.pedro.follower(), path3()),
                follow(robot.pedro.follower(), path4()),
                robot.intake.intake(),
                waitMs(1250),
                robot.intake.stop(),
                follow(robot.pedro.follower(), path5()),
                robot.shooter.shoot(),
                waitMs(1400),
                robot.shooter.stop(),
                follow(robot.pedro.follower(), path6()),
                robot.intake.intake(),
                waitMs(1250),
                robot.intake.stop(),
                follow(robot.pedro.follower(), path7()),
                follow(robot.pedro.follower(), path8()),
                robot.shooter.shoot(),
                waitMs(1400),
                robot.shooter.stop(),
                follow(robot.pedro.follower(), path9()),



    }


}
