package org.firstinspires.ftc.teamcode.subsystems;

import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.subsystems.Constants.transferConstants;

import dev.nextftc.hardware.actuators.NextCRServo;
import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.robot.Mechanism;
import dev.nextftc.robot.opmode.NextTeleop;

@NextTeleop
public class transfer implements Mechanism {

    //CHANGE FOR MOTOR Pls
    private final NextMotor transfer = new NextMotor("transfer");

    /**
     * Turn on transfer mechanism (hopper)
     * @return Command
     */
    public Command turnOn(){
        return instant(() -> transfer.setThrottle(transferConstants.MaxThrottle));
    }

    /**
     * Turn off transfer mechanism (hopper)
     * @return Command
     */
    public Command turnOff(){
        return instant(() -> transfer.setThrottle(transferConstants.turnOff));

    }

    /**
     * Turn on transfer mechanism (run it backwards)
     * @return Command
     */
    public Command MoveBackwards(){
        return instant(() -> transfer.setThrottle(-(transferConstants.MaxThrottle)));
    }


}
