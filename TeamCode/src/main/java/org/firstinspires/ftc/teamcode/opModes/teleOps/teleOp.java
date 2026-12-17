package org.firstinspires.ftc.teamcode.opModes.teleOps;


import org.firstinspires.ftc.teamcode.robot;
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

        //// Shooting mechanism gamepad Bindings
        gp2.dpadLeft().toggleOnTrue(robot.aShooter.adjustToPollen());
        gp2.dpadRight().toggleOnTrue(robot.aShooter.adjustToNectar());
        gp2.dpadUp().toggleOnTrue(robot.aShooter.shootPShooter());
        gp2.dpadDown().toggleOnTrue(robot.aShooter.shootNShooter());
        gp2.leftBumper().toggleOnTrue(robot.aShooter.stopAdjustShooter());
        gp1.b().toggleOnTrue(robot.pShooter.shoot());

        //// Transfer/Hopper system gamepad bindings
        gp2.leftBumper().toggleOnTrue(robot.transfer.turnOn());
        gp2.leftBumper().toggleOnFalse(robot.transfer.turnOff());
        gp1.dpadRight().toggleOnTrue(robot.aShooter.adjustToNectar());
        gp1.dpadLeft().toggleOnTrue(robot.aShooter.adjustToPollen());
        gp1.dpadUp().toggleOnTrue(robot.aShooter.shootNShooter());
        gp1.dpadDown().toggleOnTrue(robot.aShooter.stopAdjustShooter());
        gp2.leftBumper().toggleOnTrue(robot.aShooter.shootPShooter());
        gp1.a().whileTrue(robot.intake.runIntake());
        gp1.a().onFalse(robot.intake.stopIntake());
        //// Slap down mechanism gamepad bindings
        gp2.a().toggleOnTrue(robot.slapdown.GoUp());
        gp2.a().toggleOnFalse(robot.slapdown.GoDown());
        gp1.x().onTrue(robot.crollers.moveNectarRoller());
        gp1.x().onTrue(robot.crollers.movePollenRoller());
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
