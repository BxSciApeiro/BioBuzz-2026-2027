package org.firstinspires.ftc.teamcode.opModes.teleOps;


import static com.pedropathing.ivy.commands.Commands.instant;

import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.changingPShoot;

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
    }

    @Override
    public void start() {
        Trigger.Companion.getDefaultEventLoop().clear();

        CommandGamepad gp1 = new CommandGamepad(gamepad1);
        CommandGamepad gp2 = new CommandGamepad(gamepad2);
        gp1.b().toggleOnTrue(robot.pShooter.shoot());
        gp1.b().toggleOnFalse(robot.pShooter.stop());


//        gp1.y().toggleOnTrue(robot.aShooter.adjustToPollen());
//        gp1.a().toggleOnTrue(robot.aShooter.adjustToNectar());
//
//        gp1.x().toggleOnTrue(robot.aShooter.shootPShooter());
//        gp1.x().toggleOnFalse(robot.aShooter.stopAdjustShooter());

        gp2.dpadUp().onTrue(instant(() -> robot.SITGroup.changePTarget(100)));
        gp2.dpadDown().onTrue(instant(() -> robot.SITGroup.changePTarget(-100)));

        gp2.dpadRight().onTrue(instant(() -> robot.SITGroup.changeATarget(100)));
        gp2.dpadLeft().onTrue(instant(() -> robot.SITGroup.changeATarget(-100)));



        //// our non Existant transfer ig
        //gp2.leftBumper().toggleOnTrue(robot.transfer.turnOn());
        //gp2.leftBumper().toggleOnFalse(robot.transfer.turnOff());

        //// Intake stuff ig
        gp1.leftBumper().whileTrue(robot.intake.runIntake());
        gp1.leftBumper().onFalse(robot.intake.stopIntake());
        gp1.rightBumper().whileTrue((robot.intake.runBackwards()));
        gp1.rightBumper().onFalse(robot.intake.stopIntake());
        // What if we made d-pad buttons to account for intake and roller
        //So like dpadup is rollers
        //dpad down is stop intake
        //dpad left is run intake backwards
        //dpad right is run intake front
        // Or we can assign the triggers and the bumper buttons for the intake which might be
        //a little more tedious

        ////Slapdown
        gp1.square().toggleOnTrue(robot.slapdown.GoUp());
        gp1.square().toggleOnFalse(robot.slapdown.GoDown());

        ////Counter Rollers
        robot.crollers.movePollenRoller();
        robot.crollers.moveNectarRoller();

        ///Theoretical Code for second driver
        /*
        int ACount = 0, PCount = 0, AdjustN = 0;
        if (ACount % 2 == 0){
            gp2.x().toggleOnTrue(robot.pShooter.shoot());
            ACount++;
        } else if (ACount % 2 == 1){
            gp2.x().toggleOnTrue(robot.pShooter.stop());
            ACount--;
        }
        if (PCount % 2 == 0){
            gp2.y().toggleOnTrue(robot.pShooter.shoot());
            PCount++;
        } else if (PCount % 2 == 1){
            gp2.y().toggleOnTrue(robot.pShooter.stop());
            PCount--;
        }
        //FIx this to adjust
        if (AdjustN % 2 == 0){
            gp2.y().toggleOnTrue(robot.aShooter.adjustToPollen());
            AdjustN++;
        } else if (AdjustN % 2 == 1){
            gp2.a().toggleOnTrue(robot.aShooter.adjustToNectar());
            AdjustN--;
        }

         */





        robot.setGamepad(gp1);
        robot.setGamepad(gp2);




    }

    @Override
    public void periodic() {
        robot.pedro.follower().manual(gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);
        Telemetry.log("pose x", robot.pedro.follower().pose().x());
        Telemetry.log("pose y", robot.pedro.follower().pose().y());
        Telemetry.log("heading", robot.pedro.follower().pose().heading());
        Telemetry.log("target", changingPShoot);
//        robot.COLORGroup.Display();
//        Telemetry.log("isred?, ", robot.COLORGroup.isRedDetected());
    }
}





