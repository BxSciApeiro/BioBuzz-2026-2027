package org.firstinspires.ftc.teamcode.subsystems;



import org.firstinspires.ftc.teamcode.subsystems.Constants.slapDownConstants;
import com.pedropathing.ivy.Command;

import dev.nextftc.hardware.actuators.NextServo;
import dev.nextftc.robot.Mechanism;

public class slapDown implements Mechanism {

    private final NextServo slapDown = new NextServo("SlapDown");

    /**
     * Makes the slapdown go up
     *
     * @return Command
     */
    public Command GoUp() {
        return instant(() -> slapDown.setPosition(slapDownConstants.TopPos));
    }

    /**
     * Makes the slapdown go down.
     *
     * @return Command
     */
    public Command GoDown() {
        return instant(() -> slapDown.setPosition(slapDownConstants.BottomPos));
    }

    public Command TestGoUp(double pos) {
        return instant(() -> slapDown.setPosition(pos));
    }

    /**
     * Makes the slapdown go down.
     *
     * @return Command
     */
    public Command TestGoDown(double pos) {
        return instant(() -> slapDown.setPosition(pos));
    }

    @Override
    public Command getDefaultCommand() {
        return GoUp();
    }
}