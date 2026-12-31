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
import com.qualcomm.robotcore.eventloop.opmode.Disabled;

import org.firstinspires.ftc.teamcode.robot;

import dev.nextftc.robot.opmode.NextAutonomous;
import dev.nextftc.robot.opmode.NextOpMode;

@Disabled //Delete this when you make your code: this is just so te template is not loaded onto the robot
// this name is the one that will be displaced on our driver hub
// thus make sure your name is descriptive
@NextAutonomous(name = "Red Two Tilt Opposite Side")

// you would replace "autoTemplate" with the name of your auto
// here it may be smarter to do something shorter, as this name isnt displayed
public class red_two_tilt_opposite extends NextOpMode {
    private final robot robot;

    public red_two_tilt_opposite(robot robot) {
        super (robot);
        this.robot = robot;
        robot.pedro.follower().setPose(start);
    }

    // Copy all poses from pedro pathing vizualizer
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(58.75, 10.75, 90);
    private final Pose path1 = poseFactory.of(58.75, 22.75, 90);
    private final Pose point2Start = poseFactory.of(58.75, 22.75, 90);
    private final Pose point2 = poseFactory.of(46.75, 136.75, 90);
    private final Pose point2Control1 = poseFactory.of(-28.5, 91.75, 0);
    private final Pose point2Control2 = poseFactory.of(34.75, 70.75, 0);
    private final Pose point2Control3 = poseFactory.of(52.75, 106.75, 0);
    private final Pose point3Start = poseFactory.of(46.75, 136.75, 90);
    private final Pose point3 = poseFactory.of(58.75, 106.75, -90);
    private final Pose point4Start = poseFactory.of(58.75, 106.75, -90);
    private final Pose point4 = poseFactory.of(4.75, 106.75, 0);

    public Path path1() {
        return Paths.line(start, path1).linear(start, path1);
    }

    public Path path2() {
        return Paths.curve(point2Start, point2Control1, point2Control2, point2Control3, point2).linear(point2Start, point2);
    }

    public Path path3() {
        return Paths.line(point3Start, point3).linear(point3Start, point3);
    }

    public Path path4() {
        return Paths.line(point4Start, point4).linear(point4Start, point4);
    }
    @Override
    public void start() {

        // If interested, someone may also consider creating a file with all
        // commands that are repeated in auto. Ex) in a new file create a shoot command
        // that turns on the shooter, turns on the transfer, waits, and then turns it off.

        // Create auto commands. Here, sequential is used which runs each command one after another
        // The opposite of this would be parallel, which runs each command simultaneously
        Command auto = sequential(
                follow(robot.pedro.follower(), path1()), //use follow command to make the robot follow the path you made
                robot.SITGroup.ShootSeq(),
                robot.slapdown.GoDown(),
                parallel(
                        follow(robot.pedro.follower(), path2()),
                        robot.intake.runIntake(),
                        waitMs(1000),
                        robot.intake.stopIntake()), // get more balls and collect
                robot.slapdown.GoUp(),
                follow(robot.pedro.follower(), path3()), // go to opposite side
                robot.SITGroup.ShootSeq(),
                follow(robot.pedro.follower(), path4()) // go to park
        );

        // Note if you are using a method from one of our classes that is NOT already a command you must do this:
        // instant(() -> robot.shooter.setPowerOff()
        // This will turn the given method into a runnable command
        auto.schedule();
    }

}
