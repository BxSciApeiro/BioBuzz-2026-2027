package org.firstinspires.ftc.teamcode.subsystems;


import static com.pedropathing.ivy.groups.Groups.parallel;

import static org.firstinspires.ftc.teamcode.robot.asstate;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.nectarD;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.nectarP;
import static org.firstinspires.ftc.teamcode.robot.psstate;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.nectarkV;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.pollenD;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.pollenP;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.pollenkV;

import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.robot;

import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.hardware.actuators.NextServo;
import dev.nextftc.robot.Mechanism;
import dev.nextftc.units.Units;
import dev.nextftc.units.measuretypes.AngularVelocity;

public class aShooter implements Mechanism {
    public void setVelocity(double vel) {
        adjustableShooter.setVelocitySetpoint(new AngularVelocity(vel, Units.RadiansPerSecond));
    }

    public void setKp(double val) {
        adjustableShooter.getVelocityConstants().setKP(val);
    }

    public void setKd(double val) {
        adjustableShooter.getVelocityConstants().setKD(val);
    }

    public void setKv(double val) {
        adjustableShooter.getVelocityConstants().setKV(val);
    }

    public double getEncoderVel() {
        return adjustableShooter.getEncoderVelocity().getMagnitude();
    }

    public enum ballType {
        POLLEN,
        NECTAR,
        UNKNOWN
    }
    private ballType balltype = ballType.UNKNOWN;
    private final NextMotor adjustableShooter = new NextMotor("nectarShooter");
    private final NextServo adjust = new NextServo("ServoAdjust");

    private final double pollenPos = 0.3, nectarPos = 0, ThrottleNone = 0.0, setNThrottle = 0.7, setPThrottle = 0.7;

    public void setBallType (ballType balltype) {
        switch(balltype) {
            case POLLEN:
                adjustableShooter.getVelocityConstants().setKP(pollenP);
                adjustableShooter.getVelocityConstants().setKD(pollenD);
                adjustableShooter.getVelocityConstants().setKV(pollenkV);
                break;
            case NECTAR:
                adjustableShooter.getVelocityConstants().setKV(nectarkV);
                adjustableShooter.getVelocityConstants().setKP(nectarP);
                adjustableShooter.getVelocityConstants().setKD(nectarD);
                break;
        }
    }
    public Command adjustToPollen(){
        return parallel(
                instant(() -> setBallType(ballType.POLLEN)),
                instant(() -> balltype = ballType.POLLEN),
                instant(()-> adjust.setPosition(pollenPos))
        );
    }
    public Command adjustToNectar(){
        return parallel(
                instant(() -> setBallType(ballType.NECTAR)),
                instant(() -> balltype = ballType.NECTAR),
                instant(()-> adjust.setPosition(nectarPos))
        );
    }

    public Command shootNShooter(){
        return instant(()-> asstate = robot.ASSTATE.PRIMEDN);
    }
    public Command shootPShooter(){
        return instant(()-> asstate = robot.ASSTATE.PRIMEDP);
    }
    public Command stopAdjustShooter(){
        return instant(()-> asstate = robot.ASSTATE.UNPRIMED);
    }

    public Command adjustHoodtoNectar(double pos) {
        return instant(()-> adjust.setPosition(pos));
    }

    public Command adjusttoZero() {
        return instant(() -> adjust.setPosition(0));
    }


    public Command adjustHoodtoPollen(double pos) {
        return instant(() -> adjust.setPosition(pos));
    }

    public double getAdjustPosition() {
        return adjust.getPosition();
    }
    public ballType getBallType(){
        return balltype;
    }

    @Override
    public void periodic() {
        adjustableShooter.update();
    }

}
