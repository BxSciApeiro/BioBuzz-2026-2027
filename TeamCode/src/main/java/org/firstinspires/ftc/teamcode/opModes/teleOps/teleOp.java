package org.firstinspires.ftc.teamcode.opModes.teleOps;


import static com.bylazar.telemetry.PanelsTelemetry.INSTANCE;
import static com.pedropathing.ivy.commands.Commands.instant;

import static org.firstinspires.ftc.teamcode.pedro.Constants.xTarget;
import static org.firstinspires.ftc.teamcode.pedro.Constants.yTarget;
import static org.firstinspires.ftc.teamcode.robot.alliance;
import static org.firstinspires.ftc.teamcode.robot.asstate;
import static org.firstinspires.ftc.teamcode.robot.psstate;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.changingAShoot;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.changingPShoot;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.headingD;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.headingP;

import com.bylazar.telemetry.TelemetryManager;
import com.pedropathing.controllers.PIDController;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import com.pedropathing.utils.Angle;

import org.firstinspires.ftc.teamcode.robot;

import dev.nextftc.robot.opmode.NextOpMode;
import dev.nextftc.robot.opmode.NextTeleop;
import dev.nextftc.robot.triggers.CommandGamepad;
import dev.nextftc.robot.triggers.Trigger;
import dev.nextftc.telemetry.Telemetry;

@SuppressWarnings("Class 'teleop' is never used")
@NextTeleop(name = "test")
public class teleOp extends NextOpMode {
    private final robot robot;

    public teleOp(robot robot ) {
        super(robot);
        this.robot = robot;
        robot.pedro.follower().setPose(new Pose(70.75, 70.75, Math.toRadians(90)));


    }
    public static TelemetryManager panelsT = INSTANCE.getTelemetry();


    @Override
    public void start() {
        Trigger.Companion.getDefaultEventLoop().clear();

        CommandGamepad gp1 = new CommandGamepad(gamepad1);
        CommandGamepad gp2 = new CommandGamepad(gamepad2);

        //// Shooter and counter rollers bound to the same thing
        gp1.circle().toggleOnTrue(robot.pShooter.shoot());
        gp1.square().toggleOnTrue(robot.aShooter.shoot());
        gp1.circle().toggleOnTrue(robot.crollers.movePollenRoller());
        gp1.square().toggleOnTrue(robot.crollers.moveNectarRoller());
        gp1.triangle().onTrue(robot.aShooter.adjustToNectar());
        gp1.cross().onTrue(robot.aShooter.adjustToPollen());

        gp1.dpadRight().onTrue(robot.pShooter.stop());
        gp1.dpadLeft().onTrue(robot.aShooter.stopAdjustShooter());
        gp1.dpadRight().onTrue(robot.crollers.stopPollenRoller());
        gp1.dpadLeft().onTrue(robot.crollers.stopNectarRoller());

        //// Intake stuff ig
        gp1.leftBumper().whileTrue(robot.intake.runIntake());
        gp1.leftBumper().onFalse(robot.intake.stopIntake());
        gp1.rightBumper().whileTrue((robot.intake.runBackwards()));
        gp1.rightBumper().onFalse(robot.intake.stopIntake());

        //// Slapdown
        gp2.triangle().toggleOnTrue(robot.slapdown.GoDown());
        gp2.x().toggleOnTrue(robot.slapdown.GoUp());

        //// GP2 Code, changes target
        gp2.dpadUp().onTrue(instant(() -> robot.SITGroup.changePTarget(100)));
        gp2.dpadDown().onTrue(instant(() -> robot.SITGroup.changePTarget(-100)));

        gp2.dpadRight().onTrue(instant(() -> robot.SITGroup.changeATarget(100)));
        gp2.dpadLeft().onTrue(instant(() -> robot.SITGroup.changeATarget(-100)));


        robot.setGamepad(gp1);
        robot.setGamepad(gp2);

        alliance = org.firstinspires.ftc.teamcode.robot.ALLIANCE.RED;


    }

    @Override
    public void periodic() {
        boolean primed = psstate == org.firstinspires.ftc.teamcode.robot.PSSTATE.PRIMEDP || asstate == org.firstinspires.ftc.teamcode.robot.ASSTATE.PRIMEDP || asstate == org.firstinspires.ftc.teamcode.robot.ASSTATE.PRIMEDN;
        DrivePowers drivePower = new DrivePowers(-gamepad1.left_stick_y, -gamepad1.left_stick_x, -gamepad1.right_stick_x);
        PIDController headingPid = new PIDController(headingP,0,headingD);
        double headingGoal = robot.SITGroup.autoAlign(robot.SITGroup.getXDiff(), robot.SITGroup.getYDiff());
        double headingError = Angle.turnDirection(robot.pedro.follower().pose().heading(), headingGoal) * Angle.smallestDifference(robot.pedro.follower().pose().heading(), headingGoal);

        if (primed) {
            double power = headingPid.calculate(headingGoal, headingError);
            ManualDrive.driveOrHold(
                    robot.pedro.follower(),
                    -gamepad1.left_stick_y,
                    -gamepad1.left_stick_x,
                    power
            );
        }  else {
            ManualDrive.driveOrHold(
                    robot.pedro.follower(),
                    drivePower);
        }
    Telemetry.log("pose x", robot.pedro.follower().pose().x());
        Telemetry.log("pose y", robot.pedro.follower().pose().y());
        Telemetry.log("heading", robot.pedro.follower().pose().heading());
        Telemetry.log("p target", changingPShoot);
        Telemetry.log("a target, ", changingAShoot);
        Telemetry.log("xTarget", xTarget);
        Telemetry.log("yTarget", yTarget);
        Telemetry.log("alliance", robot.getAlliance());
        Telemetry.log("get x diff", robot.SITGroup.getXDiff());
        Telemetry.log("get y diff", robot.SITGroup.getYDiff());
        Telemetry.log("This should match x diff, ", xTarget-robot.pedro.follower().pose().x());
        Telemetry.log("This should match y diff, ", yTarget-robot.pedro.follower().pose().y());
        Telemetry.log("Atan2 ",                     robot.SITGroup.autoAlign(robot.SITGroup.getXDiff(), robot.SITGroup.getYDiff()));
        double distance = Math.sqrt(Math.pow(robot.SITGroup.getXDiff(), 2) + Math.pow(robot.SITGroup.getYDiff(), 2));
        Telemetry.log("distance to goal", distance );
        panelsT.addData("goal", headingGoal);
        panelsT.addData("error", headingError);
        panelsT.update();
//        robot.COLORGroup.Display();
//        Telemetry.log("isred?, ", robot.COLORGroup.isRedDetected());
    }
}





