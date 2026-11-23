package org.firstinspires.ftc.teamcode.subsystems.Constants;

import com.bylazar.configurables.annotations.Configurable;

import dev.nextftc.units.Units;
import dev.nextftc.units.measuretypes.Angle;
import dev.nextftc.units.measuretypes.AngularVelocity;

@Configurable
public class shooterConstant {
    public static double pollenkV = 0.0018;
    public static double nectarkV = 0.5;

    public static double ticksperrev = 29;
    public static Angle anglePerCount = new Angle(4.615493, Units.Radians); // ticksperrev/2pi to get radians per tick
    public static AngularVelocity offVelocity = new AngularVelocity(0, Units.RadiansPerSecond);
    public static double pollenP = 0.001;
    public static double pollenD = 0.00001;
    public static double nectarP;
    public static double nectarD;
    public static double target;
    public static double nectarTarget;
    public static AngularVelocity tps = new AngularVelocity(target, Units.RadiansPerSecond);
    public static AngularVelocity nectarTPS = new AngularVelocity(nectarTarget, Units.RadiansPerSecond);

}
