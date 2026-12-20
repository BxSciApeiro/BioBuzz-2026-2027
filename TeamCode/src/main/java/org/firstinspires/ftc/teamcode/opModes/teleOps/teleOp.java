package org.firstinspires.ftc.teamcode.opModes.teleOps;


import org.firstinspires.ftc.teamcode.robot;
import org.firstinspires.ftc.teamcode.subsystems.aShooter;

import dev.nextftc.robot.opmode.NextOpMode;
import dev.nextftc.robot.opmode.NextTeleop;
import dev.nextftc.robot.triggers.CommandGamepad;
import dev.nextftc.robot.triggers.Trigger;
import dev.nextftc.telemetry.Telemetry;

import com.bylazar.field.FieldManager;
import com.bylazar.field.PanelsField;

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

        ////// Shooting mechanism gamepad Bindings \\\\\\
        gp1.b().toggleOnTrue(robot.pShooter.shoot());
        gp1.b().toggleOnFalse(robot.pShooter.stop());

        gp1.y().toggleOnTrue(robot.aShooter.adjustToPollen());
        gp1.a().toggleOnFalse(robot.aShooter.adjustToNectar());

        /*
        if (robot.aShooter.getBallType() == aShooter.ballType.POLLEN){
            gp1.x().toggleOnTrue(robot.aShooter.shootPShooter());
            gp1.x().toggleOnFalse(robot.aShooter.stopAdjustShooter());
        } else if (robot.aShooter.getBallType() == aShooter.ballType.NECTAR){
            gp1.x().toggleOnTrue(robot.aShooter.shootNShooter());
            gp1.x().toggleOnFalse(robot.aShooter.stopAdjustShooter());
        } else {
            gp1.x().toggleOnFalse(robot.aShooter.stopAdjustShooter());
            gp1.x().toggleOnTrue(robot.aShooter.shootPShooter());
            Telemetry.log("Unknown position for ashooter: ", aShooter.ballType.UNKNOWN);
        }

         */


        ////// Transfer/Hopper system gamepad bindings \\\\\\

        //// our non Existant transfer ig
        //gp2.leftBumper().toggleOnTrue(robot.transfer.turnOn());
        //gp2.leftBumper().toggleOnFalse(robot.transfer.turnOff());

        //// Intake stuff ig
        gp1.dpadRight().onTrue(robot.intake.runIntake());
        gp1.dpadDown().onTrue(robot.intake.stopIntake());
        gp1.dpadLeft().onTrue((robot.intake.runBackwards()));

        ////// Slap down & rollers mechanism gamepad bindings \\\\\\

        ////Slapdown
        gp1.leftBumper().toggleOnFalse(robot.slapdown.GoUp());
        gp1.leftBumper().toggleOnTrue(robot.slapdown.GoDown());

        ////Counter Rollers
        gp1.dpadUp().onTrue(robot.crollers.moveNectarRoller());
        gp1.dpadUp().onTrue(robot.crollers.movePollenRoller());

        robot.setGamepad(gp1);




    }

    @Override
    public void periodic() {
        robot.pedro.follower().manual(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);
        Telemetry.log("pose x", robot.pedro.follower().pose().x());
        Telemetry.log("pose y", robot.pedro.follower().pose().y());
        Telemetry.log("heading", robot.pedro.follower().pose().heading());
//        robot.COLORGroup.Display();
//        Telemetry.log("isred?, ", robot.COLORGroup.isRedDetected());
    }
}





