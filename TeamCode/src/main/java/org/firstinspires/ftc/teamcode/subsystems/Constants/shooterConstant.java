package org.firstinspires.ftc.teamcode.subsystems.Constants;

import com.bylazar.configurables.annotations.Configurable;

import dev.nextftc.units.Units;
import dev.nextftc.units.measuretypes.Angle;
import dev.nextftc.units.measuretypes.AngularVelocity;

@Configurable
public class shooterConstant {
    public static double pollenkV = 0.00011;
    public static double nectarkV = 0.0001;

    public static double ticksperrev = 29;
    public static Angle anglePerCount = new Angle(4.615493, Units.Radians); // ticksperrev/2pi to get radians per tick
    public static AngularVelocity offVelocity = new AngularVelocity(0, Units.RadiansPerSecond);
    public static double pollenP = 0.0009;
    public static double pollenD = 0.00001;
    public static double nectarP = 0.001;
    public static double nectarD = 0.00001;
    public static double pShooterTarget;
    public static double aShooterTarget;
    public static double nectarTarget;
    public static double changingPShoot = 6500;
    public static double changingAShoot = -7000;
    public static double headingP = 1.1;
    public static double headingD= 1.1;
}
