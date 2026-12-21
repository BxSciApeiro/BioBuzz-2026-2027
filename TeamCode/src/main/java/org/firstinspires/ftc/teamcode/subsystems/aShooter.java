package org.firstinspires.ftc.teamcode.subsystems;


import static com.pedropathing.ivy.groups.Groups.parallel;

import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.aShooterTarget;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.nectarD;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.nectarP;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.nectarkV;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.noTarget;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.pShooterTarget;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.pollenD;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.pollenP;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.pollenkV;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.stopD;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.stopP;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.stopkV;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.theoreticalATarget;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.theoreticalPTarget;

import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.ballType;


import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.robot;
import org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant;

import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.hardware.actuators.NextServo;
import dev.nextftc.robot.Mechanism;
import dev.nextftc.units.Units;
import dev.nextftc.units.measuretypes.AngularVelocity;
import dev.nextftc.hardware.actuators.NextMotor;

public class aShooter implements Mechanism {

    private final NextMotor adjustableShooter = new NextMotor("nectarShooter");

    ////We need to reverse this servo somehow...
    private final NextServo adjust = new NextServo("ServoAdjust");

    private ballType balltype = shooterConstant.AShooterBallType;

    ////Sets target Velocity and Shoots vased off of PID constants (setKp etc...)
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


    private final double pollenPos = 0.3, nectarPos = 0, noPos = 0.0;

    public void updatePID (ballType balltype) {
        switch(balltype) {
            case POLLEN:
                aShooterTarget = theoreticalPTarget;
                adjustableShooter.getVelocityConstants().setKP(pollenP);
                adjustableShooter.getVelocityConstants().setKD(pollenD);
                adjustableShooter.getVelocityConstants().setKV(pollenkV);
                break;
            case NECTAR:
                aShooterTarget = theoreticalATarget;
                adjustableShooter.getVelocityConstants().setKV(nectarkV);
                adjustableShooter.getVelocityConstants().setKP(nectarP);
                adjustableShooter.getVelocityConstants().setKD(nectarD);
                break;
            case UNPRIMED:
                aShooterTarget = noTarget;
                adjustableShooter.getVelocityConstants().setKV(stopkV);
                adjustableShooter.getVelocityConstants().setKP(stopP);
                adjustableShooter.getVelocityConstants().setKD(stopD);
        }
    }

    //// Adjust Code wise
    public Command adjustToPollen(){
        return parallel(
                instant(() -> balltype = ballType.POLLEN),
                adjustHoodtoPollen(pollenPos)
        );
    }
    public Command adjustToNectar(){
        return parallel(
                instant(() -> balltype = ballType.NECTAR),
                adjustHoodtoNectar(nectarPos)
        );
    }

    ////This is not what you think it is trust me
    public Command shootNShooter(){
        return instant(()-> balltype = ballType.NECTAR);
    }
    public Command shootPShooter(){
        return instant(()-> balltype = ballType.POLLEN);
    }
    public Command stopAdjustShooter(){
        return instant(()-> balltype = ballType.UNPRIMED);
    }



    ////This is all just adjusting the adjustable shooter
    public Command adjustHoodtoNectar(double pos) {
        return instant(()-> adjust.setPosition(pos));
    }

    public Command adjusttoZero() {
        return instant(() -> adjust.setPosition(noPos));
    }


    public Command adjustHoodtoPollen(double pos) {
        return instant(() -> adjust.setPosition(pos));
    }

    public double getAdjustPosition() {
        return adjust.getPosition();
    }



    ////Returns ball type
    public ballType getBallType(){
        return balltype;
    }


    ////Theoretical problem solver??? -Daniel might know better

    @Override
    public void periodic() {
        adjustableShooter.update();
    }

}
