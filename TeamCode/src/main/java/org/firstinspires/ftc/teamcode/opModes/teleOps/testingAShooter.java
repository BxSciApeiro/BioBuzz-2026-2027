package org.firstinspires.ftc.teamcode.opModes.teleOps;

import static com.bylazar.telemetry.PanelsTelemetry.INSTANCE;
import static com.pedropathing.ivy.commands.Commands.instant;
import static org.firstinspires.ftc.teamcode.robot.asstate;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.aShooterTarget;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.nectarD;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.nectarP;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.nectarTarget;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.nectarkV;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.pShooterTarget;

import com.bylazar.telemetry.TelemetryManager;

import org.firstinspires.ftc.teamcode.robot;

import dev.nextftc.robot.opmode.NextOpMode;
import dev.nextftc.robot.opmode.NextTeleop;
import dev.nextftc.robot.triggers.CommandGamepad;
import dev.nextftc.robot.triggers.Trigger;
import dev.nextftc.telemetry.Telemetry;


@NextTeleop
public class testingAShooter extends NextOpMode {
    private final robot robot;
    public static TelemetryManager panelsT = INSTANCE.getTelemetry();


    public testingAShooter(robot robot ) {
        super (robot);
        Trigger.Companion.getDefaultEventLoop().clear();
        this.robot = robot ;}

    @Override
    public void start() {
        CommandGamepad gp1 = new CommandGamepad(gamepad1);
        gp1.a().whileTrue(robot.intake.runIntake());
        gp1.a().onFalse(robot.intake.stopIntake());
        gp1.a().whileTrue(robot.crollers.movePollenRoller());
        gp1.a().whileTrue(robot.crollers.moveNectarRoller());
        gp1.a().onFalse(robot.crollers.stopNectarRoller());
        gp1.a().onFalse(robot.crollers.stopPollenRoller());
        gp1.b().onTrue(robot.aShooter.shootPShooter());
        gp1.square().onTrue(robot.pShooter.shoot());
        gp1.circle().onTrue(robot.aShooter.adjustToPollen());
        gp1.triangle().onTrue(robot.aShooter.adjustToNectar());
    }

    @Override
    public void periodic() {
        robot.aShooter.setKp(nectarP);
        robot.aShooter.setKd(nectarD);
        robot.aShooter.setKv(nectarkV);
        Telemetry.log("state", asstate.name());
        Telemetry.log("servo pos", robot.aShooter.getPosition());
        panelsT.addData("shooter vel, ", robot.aShooter.getEncoderVel());
        panelsT.addData("target", aShooterTarget);
        panelsT.update();

    }
}
