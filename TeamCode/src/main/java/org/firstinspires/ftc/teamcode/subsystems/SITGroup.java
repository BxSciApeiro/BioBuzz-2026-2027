package org.firstinspires.ftc.teamcode.subsystems;

import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.target;
import com.pedropathing.ivy.Command;
import static org.firstinspires.ftc.teamcode.pedro.Constants.xTarget;
import static org.firstinspires.ftc.teamcode.pedro.Constants.yTarget;


import org.firstinspires.ftc.teamcode.robot;

import dev.nextftc.robot.Mechanism;
import dev.nextftc.v2.pedro.PedroMechanism;

public class SITGroup implements Mechanism {
    private final intake intake;
    private final pShooter pshooter;
    private final transfer transfer;

    private final slapDown slapDown;
    private final PedroMechanism pedro;

    public SITGroup(intake intake, pShooter pshooter, transfer transfer, slapDown slapDown, PedroMechanism pedro) {
        this.intake = intake;
        this.pshooter = pshooter;
        this.transfer = transfer;
        this.slapDown = slapDown;
        this.pedro = pedro;
    }
    public Command ShootSeq() {
        return sequential(
                pshooter.shoot(),
                waitMs(1000),
                intake.runIntake(),
                transfer.turnOn(),
                waitMs(1000)
        );
    }
    public Command StopShoot() {
        return sequential(
                pshooter.stop(),
                intake.stopIntake(),
                transfer.turnOff()
        );
    }
    public Command ShootNStop(){
        return sequential(
                this.ShootSeq(),
                this.StopShoot()
        );
    }
    public Command takeFromFlower(){
        return sequential(
                slapDown.GoDown(),
                intake.runIntake(),
                waitMs(1000)
        );
    }
    public Command ReverseTakeFromFlower(){
        return sequential(
                slapDown.GoUp(),
                intake.stopIntake()
        );
    }
    public Command TakeNGo(){
        return sequential(
                takeFromFlower(),
                ReverseTakeFromFlower()
        );
    }
    public double autoAlign(double y, double x, robot.ALLIANCE alliance){
        double yPos = y, xPos = x;
        double xTarget = 0.0, yTarget = 0.0;

        switch (alliance) {
            case RED:
                xTarget = 84.8;
                break;
            case BLUE:
                xTarget = 57.8;
        }
        if (yPos > 70.8){
            yTarget = 84.8;
        }else {
            yTarget = 56.8;
        }

        double xDiff = xPos - xTarget;
        double yDiff = yPos - yTarget;
        double radians = Math.atan2(yDiff, xDiff);
        return radians;
    }

    public void setGoal(double y, robot.ALLIANCE alliance, double tof) {
        switch (alliance) {
            case RED:
                xTarget = 84.8 + tof*pedro.follower().velocity().vx;
                break;
            case BLUE:
                xTarget = 57.8 + tof*pedro.follower().velocity().vx;
        }
        if (y > 70.8){
            yTarget = 84.8 + tof*pedro.follower().velocity().vy;
        }else {
            yTarget = 56.8 + tof*pedro.follower().velocity().vy;
        }
    }

    public double getXDiff() {
        return pedro.follower().pose().x()-xTarget; //May need to change to pass in a double instead
    }

    public double getYDiff() {
        return pedro.follower().pose().y()-yTarget;
    }



    @Override
    public void periodic() {

        // Requires data from interpolation to work
        // Essentially, we get the distance to the goal, then pass that into interpolateRPM
        // which will output the rpm required at that distance and feed it into target
        // rememeber, shooter will be constantly shooting at rpm target
        // We also set the goal using where we are on the field (very smart Daniel!),
        // the alliance (using an enum), and the TOF, which is again interpolated
        // The TOF here is required for shooting on the move (SOTM)
//        double distance = Math.sqrt((Math.pow(getXDiff(), 2))-(Math.pow(getYDiff(),2)));
//        target = pshooter.interpolateRPM(distance);
//        setGoal(pedro.follower().pose().y(), robot.getAlliance(), pshooter.interpolateTOF(distance));
    }
}
