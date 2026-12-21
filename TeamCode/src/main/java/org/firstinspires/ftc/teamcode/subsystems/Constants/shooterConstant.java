package org.firstinspires.ftc.teamcode.subsystems.Constants;

import com.bylazar.configurables.annotations.Configurable;

import dev.nextftc.units.Units;
import dev.nextftc.units.measuretypes.Angle;
import dev.nextftc.units.measuretypes.AngularVelocity;

@Configurable
public class shooterConstant {
    public static double pollenkV = 0.0001, nectarkV = 0.0001, stopkV = 0.0;
    public static double ticksperrev = 29;
    public static Angle anglePerCount = new Angle(4.615493, Units.Radians); // ticksperrev/2pi to get radians per tick
    public static AngularVelocity offVelocity = new AngularVelocity(0, Units.RadiansPerSecond);
    public static double pollenP = 0.001, pollenD = 0.00001;
    public static double nectarP = 0.001, nectarD = 0.00001;
    public static double stopP = 0.0, stopD = 0.0;
    public static double pShooterTarget, aShooterTarget, nectarTarget;
    public static double theoreticalPTarget = -6500, theoreticalATarget = -6500, noTarget;

    public enum ballType {
        POLLEN,
        NECTAR,
        UNPRIMED
    }

    public static ballType AShooterBallType = ballType.UNPRIMED;
    public static ballType PShooterBallType = ballType.UNPRIMED;
}
