package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Constants {

    public static MecanumConfig driveConfig = new MecanumConfig(
            c-> {
                c.frontLeftName.set("frontLeft");
                c.frontRightName.set("frontRight");
                c.backLeftName.set("backLeft");
                c.backRightName.set("backRight");
                c.backLeftDirection.set(DcMotorSimple.Direction.FORWARD);
                c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
                c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
                c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);

            }
    );

    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("pinpoint");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_SWINGARM_POD);
        c.xPodOffset.set(3.6783680953378757);
        c.yPodOffset.set(-2.6460752712460014);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.49547602156314224);
                Controller secondaryTranslationalForward = Controller.proportional(0.18306515060445203);
                Controller primaryTranslationalLateral = Controller.proportional(0.7237256098884984);
                Controller secondaryTranslationalLateral = Controller.proportional(0.2673972745493453);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.020990612550637555));
                c.brake.set(Controller.proportionalFeedforward(0.01784202066804192));

                c.headingFeedback.set(Controller.proportional(5.813039057394961));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.07004921649270629, 0.008751449743125408));

                c.linearBrakeCoefficients.set(Matrix.diag(0.13460118128177467, 0.13197671138259165));
                c.quadraticBrakeCoefficients.set(Matrix.diag(6.561461871236497E-4, 2.526642386199032E-4));

                c.maxAchievableForwardVelocity.set(53.15650790185007);
                c.maxAchievableStrafeVelocity.set(35.84748139556604);
                c.naturalForwardDeceleration.set(35.49744955016513);
                c.naturalStrafeDeceleration.set(77.03057558667128);
            }
    );

    public static Follower create(HardwareMap h) {
        return new Follower(
                new PinpointLocalizer(h, localizerConfig),
                new Mecanum(h, driveConfig),
                new Foresight(foresightConfig)

        );
    }
    public static double xTarget;
    public static double yTarget;
    public static double stationaryXTarget;
    public static double stationaryYTarget;
    public static DrivePowers drivePowers;


}