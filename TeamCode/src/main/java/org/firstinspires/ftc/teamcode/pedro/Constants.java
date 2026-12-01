package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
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
    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("fl");
        c.frontRightName.set("fr");
        c.backLeftName.set("bl");
        c.backRightName.set("br");
        c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.frontRightDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);


    });
    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("pinpoint");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_SWINGARM_POD);

        c.xPodOffset.set(5.5);
        c.yPodOffset.set(-5.5);

        c.xPodOffset.set(-1.959);
        c.yPodOffset.set(.223);

        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });




    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.6168635655903021);
                Controller secondaryTranslationalForward = Controller.proportional(0.22791460458757415);
                Controller primaryTranslationalLateral = Controller.proportional(5.573731949218249);
                Controller secondaryTranslationalLateral = Controller.proportional(2.059345022375524);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.014852823815106065));
                c.brake.set(Controller.proportionalFeedforward(0.012624900242840156));

                c.headingFeedback.set(Controller.proportional(2.5)); //should be 2.5
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.08019313024039458, 0.007708419063450555));

                c.linearBrakeCoefficients.set(Matrix.diag(0.16798133844611737, 0.08446648233128702));
                c.quadraticBrakeCoefficients.set(Matrix.diag(8.984202694027414E-4, 0.0014875902601074694));

                c.maxAchievableForwardVelocity.set(71.43596038649);
                c.maxAchievableStrafeVelocity.set(51.22556859600619);
                c.naturalForwardDeceleration.set(45.60306359972342);
                c.naturalStrafeDeceleration.set(83.63312012366195);
            }
    );
    public static Follower create(HardwareMap h) {
        return new Follower(
                new PinpointLocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }


}