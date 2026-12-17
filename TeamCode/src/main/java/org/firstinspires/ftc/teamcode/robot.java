package org.firstinspires.ftc.teamcode;

import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystems.COLORGroup;
import org.firstinspires.ftc.teamcode.subsystems.SITGroup;
import org.firstinspires.ftc.teamcode.subsystems.aShooter;
import org.firstinspires.ftc.teamcode.subsystems.colorSensor;
import org.firstinspires.ftc.teamcode.subsystems.counterRollers;
import org.firstinspires.ftc.teamcode.subsystems.intake;
import org.firstinspires.ftc.teamcode.subsystems.limeLightPlsWork;
import org.firstinspires.ftc.teamcode.subsystems.pShooter;
import org.firstinspires.ftc.teamcode.subsystems.slapDown;
import org.firstinspires.ftc.teamcode.subsystems.transfer;

import java.util.Set;

import dev.nextftc.hardware.webcams.NextLimelight;
import dev.nextftc.robot.Mechanism;
import dev.nextftc.robot.NextRobot;
import dev.nextftc.robot.triggers.CommandGamepad;
import dev.nextftc.v2.pedro.PedroMechanism;

public class robot implements NextRobot {
    //// Add the mechanisms that MAKE the robot
    public slapDown slapdown = new slapDown();
    public pShooter pShooter = new pShooter();
    public intake intake = new intake();
    public transfer transfer = new transfer();
    public PedroMechanism pedro = new PedroMechanism(Constants::create);
    public aShooter aShooter = new aShooter();
    public static CommandGamepad gamepad;
    public counterRollers crollers = new counterRollers();
    public colorSensor colorSensor = new colorSensor();


    // This might throw bc of null stuff..
    public void setGamepad(CommandGamepad opModeGamepad) {
        gamepad = opModeGamepad;
    }

    public static CommandGamepad getGamepad() {
        return gamepad;
    }

    public SITGroup SITGroup = new SITGroup(intake, pShooter, aShooter, transfer, slapdown, pedro, gamepad);

    public COLORGroup COLORGroup = new COLORGroup(colorSensor, aShooter);
    /**
     * Creates a method that returns a set of all the mechanisms on our robot
     * @return {@link Set<Mechanism>} with all the subsystems on our bot
     */

    public enum ALLIANCE {
        RED,
        BLUE
    }

    public enum PSSTATE {
        PRIMEDP,
        UNPRIMED;
    }
    public enum ASSTATE {
        PRIMEDP,
        PRIMEDN,
        UNPRIMED;
    }

    public static ALLIANCE alliance;
    public static PSSTATE psstate = PSSTATE.UNPRIMED;
    public static ASSTATE asstate = ASSTATE.UNPRIMED;

    public static ALLIANCE getAlliance() {
        if (alliance == null) {
            alliance = ALLIANCE.BLUE;
        }
        return alliance;
    }

    @Override
    public Set<Mechanism> getMechanisms() {
        return Set.of(pShooter, aShooter, intake, transfer, slapdown, pedro, SITGroup, crollers, COLORGroup);
    }

    @Override
    public void periodic() {

    }

}
