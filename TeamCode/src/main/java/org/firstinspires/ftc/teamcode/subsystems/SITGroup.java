package org.firstinspires.ftc.teamcode.subsystems;

import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.pedropathing.controllers.Controller;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.ivy.Command;

import static org.firstinspires.ftc.teamcode.pedro.Constants.stationaryXTarget;
import static org.firstinspires.ftc.teamcode.pedro.Constants.stationaryYTarget;
import static org.firstinspires.ftc.teamcode.pedro.Constants.xTarget;
import static org.firstinspires.ftc.teamcode.pedro.Constants.yTarget;
import static org.firstinspires.ftc.teamcode.robot.asstate;
import static org.firstinspires.ftc.teamcode.robot.psstate;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.aShooterTarget;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.changingAShoot;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.changingPShoot;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.nectarD;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.nectarP;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.nectarkV;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.pShooterTarget;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.pollenD;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.pollenP;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.shooterConstant.pollenkV;


import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.robot;

import dev.nextftc.robot.Mechanism;
import dev.nextftc.robot.triggers.CommandGamepad;
import dev.nextftc.v2.pedro.PedroMechanism;

public class SITGroup implements Mechanism {
    private final intake intake;
    private final pShooter pshooter;
    private final transfer transfer;

    private final slapDown slapDown;
    private final PedroMechanism pedro;
    private final aShooter ashooter;

    public SITGroup(intake intake, pShooter pshooter, aShooter ashooter, transfer transfer, slapDown slapDown, PedroMechanism pedro, CommandGamepad gamepad) {
        this.intake = intake;
        this.pshooter = pshooter;
        this.transfer = transfer;
        this.slapDown = slapDown;
        this.pedro = pedro;
        this.ashooter = ashooter;
    }
    public Command ShootSeq() {
        return sequential(
                pshooter.shoot(),
                waitMs(1500),
                intake.runIntake(),
                waitMs(4000)
        );
    }
    public Command StopShoot() {
        return sequential(
                pshooter.stop(),
                intake.stopIntake()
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

    public Command intakeTransferOn() {
        return parallel(
                intake.runIntake(),
                transfer.turnOn()
        );
    }
    public Command intakeTransferBack() {
        return parallel(
                intake.runBackwards(),
                transfer.MoveBackwards()
        );
    }

    public Command intakeTransferOff() {
        return parallel(
                intake.stopIntake(),
                transfer.turnOff()
        );
    }

    /**
     * Auto align based on difference to goal
     * @param xDiff difference in x to goal
     * @param yDiff difference in y to goal
     * @return angle to turn to (atan2 of the y and x diff)
     */
    public double autoAlign(double xDiff, double yDiff){
        double radians = Math.atan2(yDiff, xDiff);
        return radians;
    }


    /**
     * Sets the hive coordinate target (run in periodic)
     * @param alliance alliance color the robot is in (required to know which hive)
     * @param y y coordinate of current robot (required to know which side of hive)
     * @param  \time of flight at the current position
     */

    public void setGoal(double y, robot.ALLIANCE alliance) {
        switch (alliance) {
            case RED:
                xTarget = 57.8;
                stationaryXTarget = 57.8;
                break;
            case BLUE:
                xTarget = 84.8;
                stationaryXTarget = 84.8;
                break;
        }
        if (y > 70.8){
            yTarget = 84.8;
            stationaryYTarget = 84.8;
        }else {
            yTarget = 56.8;
            stationaryYTarget = 56.8;
        }
    }
    public double getStationaryXDiff() {
        return pedro.follower().pose().x()-stationaryXTarget;
    }
    public double getStationaryYDiff() {
        return pedro.follower().pose().y()-stationaryYTarget;
    }
    public double getXDiff() {
        return pedro.follower().pose().x()-xTarget; //May need to change to pass in a double instead
    }

    public double getYDiff() {
        return pedro.follower().pose().y()-yTarget;
    }

    /**
     * Primes by aligning to the goal, and turning intake trigger to intake + transfer
     */
    public void prime() {
        //Maybe make the 3rd value 0?
        DrivePowers drivePower = new DrivePowers(-robot.getGamepad().leftStickY().getValue(), robot.getGamepad().leftStickX().getValue(), robot.getGamepad().rightStickX().getValue());
        ManualDrive.headingLock(
                pedro.follower(),
                (Controller) Constants.foresightConfig.headingFeedback,
                drivePower,
                autoAlign(getXDiff(), getYDiff())
        );
        robot.getGamepad().leftTrigger().isBetween(0.70, 1).toggleOnTrue(intakeTransferOn());
        robot.getGamepad().rightTrigger().isBetween(0.70, 1).toggleOnTrue(intakeTransferBack());
        robot.getGamepad().leftTrigger().isBetween(0.0, 0.69).toggleOnTrue(intakeTransferOff());
        robot.getGamepad().rightTrigger().isBetween(0.0, 0.69).toggleOnTrue(intakeTransferOff());
    }
//    /**
//     * Unprimes by turning shooters off, unaligning to the goal, and making triggers just the intake
//     */
//    public void unPrime() {
//        DrivePowers drivePower = new DrivePowers(-gamepad.leftStickY().getValue(), gamepad.leftStickX().getValue(), gamepad.rightStickX().getValue());
//        pedro.follower().manual(drivePower);
//        gamepad.leftTrigger().isBetween(0.70, 1).toggleOnTrue(intake.runIntake());
//        gamepad.rightTrigger().isBetween(0.70, 1).toggleOnTrue(intake.runBackwards());
//        gamepad.leftTrigger().isBetween(0.0, 0.69).toggleOnTrue(intake.stopIntake());
//        gamepad.rightTrigger().isBetween(0.0, 0.69).toggleOnTrue(intake.stopIntake());
//
//    }

    public void changePTarget(double changeamt) {
        changingPShoot = changingPShoot + changeamt;
    }
    public void changeATarget(double changeamt) {
        changingAShoot = changingAShoot + changeamt;
    }

    @Override
    public void periodic() {
//        // So chopped, but I think it works
//        // get distance from the goal to calculate RPM for shooters
//        double distance = Math.sqrt((Math.pow(getXDiff(), 2))+(Math.pow(getYDiff(),2)));
//        double stationaryDistance = Math.sqrt((Math.pow(getStationaryXDiff(), 2))+(Math.pow(getStationaryYDiff(), 2)));
//
//        // Set pshooter and ashooter to the static variable targets, this will constantly update and run
        (instant(() -> pshooter.setVelocity(pShooterTarget))).schedule();
        (instant(() -> ashooter.setVelocity(aShooterTarget))).schedule();


        // Switch for psstate: If primed, make the static variable target the interpolated rpm
        // if not, turn off shooter (make target 0)
        switch (psstate) {
            case PRIMEDP:
                // if u try the turn off make sure u do this :
                pshooter.setKp(pollenP);
                pshooter.setKd(pollenD);
                pshooter.setKv(pollenkV);
                pShooterTarget = changingPShoot;
                break;
            case UNPRIMED:
                // if u want to try off:
                 pShooterTarget = 0;
                 pshooter.setKp(0);
                 pshooter.setKv(0);
                break;
        }

        // Switch for asstate: If primed for nectar, make static variable based on ashooter interpolation
        // If primed for pollen, use the pshooter interpolation.
        // If unprimed, set to 0 (off)

        switch (asstate) {
            case PRIMEDN:
//
                break;
            case PRIMEDP:
                ashooter.setKp(nectarP);
                ashooter.setKd(nectarD);
                ashooter.setKv(nectarkV);
                aShooterTarget = changingAShoot;
                break;
            case UNPRIMED:
                aShooterTarget = 0;
                // similarly if u want to try off:
                ashooter.setKv(0);
                ashooter.setKp(0);
                ashooter.setKd(0);

                break;
        }



        // Create a boolean primed that describes when the robot is primed.
        // This is true when either psstate or asstate (or both) are primed.
        boolean primed  = psstate == robot.PSSTATE.PRIMEDP || asstate == robot.ASSTATE.PRIMEDP || asstate == robot.ASSTATE.PRIMEDN;


        // Requires data from interpolation to work
        // Essentially, we get the distance to the goal, then pass that into interpolateRPM
        // which will output the rpm required at that distance and feed it into target
        // rememeber, shooter will be constantly shooting at rpm target
        // We also set the goal using where we are on the field (very smart Daniel!),
        // the alliance (using an enum), and the TOF, which is again interpolated
        // The TOF here is required for shooting on the move (SOTM)
        setGoal(pedro.follower().pose().y(), robot.getAlliance());
    }
}
