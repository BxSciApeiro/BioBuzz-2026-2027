package org.firstinspires.ftc.teamcode.subsystems;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.*;
import com.pedropathing.ivy.Command;
import dev.nextftc.control.util.InterpolatingMap;
import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.robot.Mechanism;
import dev.nextftc.units.Units;

import org.firstinspires.ftc.teamcode.robot;
import org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant;

import dev.nextftc.units.measuretypes.AngularVelocity;

public class pShooter implements Mechanism {
    public NextMotor pollenShooter = new NextMotor("pollenShooter", anglePerCount);

    private ballType balltype = shooterConstant.PShooterBallType;
    //// Constructor that gets velocity constants
    public pShooter() {
        pollenShooter.getVelocityConstants().withV(pollenkV).withP(pollenP).withD(pollenD);
    }
    public void updatePID (ballType balltype) {
        switch(balltype) {
            case POLLEN:
                pShooterTarget = theoreticalPTarget;
                pollenShooter.getVelocityConstants().setKP(pollenP);
                pollenShooter.getVelocityConstants().setKD(pollenD);
                pollenShooter.getVelocityConstants().setKV(pollenkV);
                break;
            case NECTAR:
                //// YE so if it ever switches to this then smth
                //// def went wrong...
                break;
            case UNPRIMED:
                pShooterTarget = noTarget;
                pollenShooter.getVelocityConstants().setKV(stopkV);
                pollenShooter.getVelocityConstants().setKP(stopP);
                pollenShooter.getVelocityConstants().setKD(stopD);
        }
    }

    /**
     * Shoots Pollen Shooter
     * @return shooting command
     */
    public Command shoot() {
        return instant(() -> balltype = ballType.POLLEN);
    }

    /**
     * Stops Pollen Shooter from shooting
     * @return stops Shooter command
     */
    public Command stop() {
        return instant(() -> balltype = ballType.UNPRIMED);
    }

    public void setVelocity(double vel) {
        pollenShooter.setVelocitySetpoint(new AngularVelocity(vel, Units.RadiansPerSecond));
    }

    /**
     * Creates a command to stop the shooter in testing
     * @return {@link Command} that sets shooter power to 0
     */

    public double getEncoderVel() {
        return pollenShooter.getEncoderVelocity().getMagnitude();
    }

    public void setKv(double val) {
        pollenShooter.getVelocityConstants().setKV(val);

    }
    public void setKp (double val) {
        pollenShooter.getVelocityConstants().setKP(val);
    }

    public void setKd(double val) {
        pollenShooter.getVelocityConstants().setKD(val);
    }


    ////Returns ball type
    public ballType getBallType(){
        return balltype;
    }

    @Override
    public void periodic() {
        pollenShooter.update();
    }

    public double interpolateRPM(double distance) {
        InterpolatingMap<Double> RPMinterpolator = InterpolatingMap.linear();
        RPMinterpolator.put(0.0, 100.0);
        RPMinterpolator.put(4.0, 50.0);
        RPMinterpolator.put(11.0, 10.0);
        if (distance < 5) { // Smallest key here
            // Use the slope of the bottom two points to create a line
            // m = (y2-y1)/(x2-x1)
            // y - y1 = m(x-x1)
            // y = m(distance-x1) + y1
            // return y
            return 0;
        } else if (distance > 40) {//highest key here
            // Same thing but with the top two points
            return 0;
        } else {
            return RPMinterpolator.get(distance);
        }
    }

    public double interpolateTOF(double distance) {
        InterpolatingMap<Double> TOFInterpolator = InterpolatingMap.linear();
        TOFInterpolator.put(0.0, 0.1);
        TOFInterpolator.put(4.0, 10.0);
        TOFInterpolator.put(11.0, 100.0);
        if (distance < 5) { // Smallest key here
            // Use the slope of the bottom two points to create a line
            // m = (y2-y1)/(x2-x1)
            // y - y1 = m(x-x1)
            // y = m(distance-x1) + y1
            // return y
            return 0;
        } else if (distance > 40) {//highest key here
            // Same thing but with the top two points
            return 0;
        } else {
            return TOFInterpolator.get(distance);
        }    }

}
