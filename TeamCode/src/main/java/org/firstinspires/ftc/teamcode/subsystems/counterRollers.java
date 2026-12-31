package org.firstinspires.ftc.teamcode.subsystems;

import static com.pedropathing.ivy.groups.Groups.sequential;

import com.pedropathing.ivy.Command;

import dev.nextftc.hardware.actuators.NextCRServo;
import dev.nextftc.robot.Mechanism;;

public class counterRollers implements Mechanism {
    private final NextCRServo pollenRo = new NextCRServo("pollenRoller").reverse();
    private final NextCRServo nectarRo = new NextCRServo("nectarRoller");

    public Command movePollenRoller() {
        return instant(() -> pollenRo.setPower(1));
    }

    public Command moveNectarRoller() {
        return instant(() -> nectarRo.setPower(-1));
    }

    public Command stopPollenRoller() {
        return instant(() -> pollenRo.setPower(0));
    }
    public Command stopNectarRoller() {
        return instant(() -> nectarRo.setPower(0));
    }

    @Override
    public Command getDefaultCommand() {
        return sequential(
                stopNectarRoller(),
                stopPollenRoller()
        );
    }
}
