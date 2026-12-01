package org.firstinspires.ftc.teamcode.Autos;


import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.OpModeStorage;
import org.firstinspires.ftc.teamcode.Subsystems.Shooter;
import org.firstinspires.ftc.teamcode.Subsystems.indexer;
import org.firstinspires.ftc.teamcode.Subsystems.intake;
import org.firstinspires.ftc.teamcode.pedro.Constants;
//import org.firstinspires.ftc.teamcode.Subsystems.Gate;

@Autonomous
public class redAutoTwoShotExperimental extends OpMode{

    private Follower follower;
    private Shooter shooter;
    private intake intake;
    private indexer indexer;


    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(62.3995, 8.237, 270);
    private final Pose path1 = poseFactory.of(62.1625, 22.0159, 270);
    private final Pose point2Start = poseFactory.of(62.1625, 22.0159, 180);
    private final Pose point2 = poseFactory.of(35.6294, 21.9524, 180);
    private final Pose point3Start = poseFactory.of(35.6294, 21.9524, 180);
    private final Pose point3 = poseFactory.of(35.4581, 8.4857, 180);
    private final Pose point4Start = poseFactory.of(35.4581, 8.4857, 180);
    private final Pose point4 = poseFactory.of(15.2485, 8.0014, 180);
    private final Pose point5 = poseFactory.of(57.8308, 20.9576, -111.2745);
    private final Pose point5Control1 = poseFactory.of(51.1518, 3.8043, 0);
    private final Pose point6 = poseFactory.of(62.7022, 128.2626, 94.3906);
    private final Pose point6Control1 = poseFactory.of(67.8984, 60.5871, 0);
    private final Pose point7Start = poseFactory.of(62.7022, 128.2626, 90);
    private final Pose point7 = poseFactory.of(61.5604, 106.5374, 90);
    private final Pose point8Start = poseFactory.of(61.5604, 106.5374, 90);
    private final Pose point8 = poseFactory.of(33.4893, 105.92, 90);
    private final Pose point9 = poseFactory.of(33.817, 91.4539, 91.2979);
    private final Pose point10 = poseFactory.of(11.7348, 91.258, 0.5085);

    public Path path1() {
        return Paths.line(start, path1).linear(start, path1);
    }

    public Path path2() {
        return Paths.line(point2Start, point2).linear(point2Start, point2);
    }

    public Path path3() {
        return Paths.line(point3Start, point3).linear(point3Start, point3);
    }

    public Path path4() {
        return Paths.line(point4Start, point4).linear(point4Start, point4);
    }

    public Path path5() {
        return Paths.curve(point4, point5Control1, point5).reverseTangent();
    }

    public Path path6() {
        return Paths.curve(point5, point6Control1, point6).tangent();
    }

    public Path path7() {
        return Paths.line(point7Start, point7).linear(point7Start, point7);
    }

    public Path path8() {
        return Paths.line(point8Start, point8).linear(point8Start, point8);
    }

    public Path path9() {
        return Paths.line(point8, point9).reverseTangent();
    }

    public Path path10() {
        return Paths.line(point9, point10).reverseTangent();
    }

    public Command autoRoutine() {
        return sequential(
                instant(()-> shooter.shooter1SetVelocity(-2850)),
                instant(()-> shooter.shooter2SetVelocity(1375)),
                waitMs(4000),
                instant(()-> indexer.indexerSetPower(1)),
                instant(()-> shooter.setServoPositionUp()),
                waitMs(4000),
                instant(()-> shooter.setServoPositionDown()),
                instant(()-> indexer.indexerSetPower(0)),
                follow(follower, path1()),
                follow(follower, path2()),
                follow(follower, path3()),
                instant(() -> intake.setServoPositionDown()),
                waitMs(200),
                instant(() -> intake.intakeSetPower(1)),
                instant(()-> indexer.indexerSetPower(1)),
                waitMs(1000),
                follow(follower, path4() .with(Constants.foresightConfig.maxPathSpeed.at(0.5))),
                waitMs(2000),
                instant(() -> intake.intakeSetPower(0)),
                instant(()-> indexer.indexerSetPower(0)),
                follow(follower, path5()),
                instant(()-> indexer.indexerSetPower(1)),
                follow(follower, path6()),
                waitMs(2000),
                instant(()-> shooter.setServoPositionUp()),
                waitMs(4000),
                instant(() -> shooter.shooter1SetVelocity(0)),
                instant(() -> shooter.shooter2SetVelocity(0)),
                instant(()-> shooter.setServoPositionDown()),
                instant(()-> indexer.indexerSetPower(0)),
                follow(follower, path7()),
                follow(follower, path8()),
                follow(follower, path9()),
                follow(follower, path10()));

    }

    @Override
    public void init() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);//sets the starting point of your Robot
        follower.update();
        shooter = new Shooter(hardwareMap);
        indexer = new indexer(hardwareMap);
        intake = new intake(hardwareMap);

    }
    @Override
    public void start() {

        schedule(autoRoutine());
    }
    @Override
    public void loop() {
        follower.update();
        Scheduler.execute();
        Pose robotPose = follower.pose(); // returns a Pose object
        telemetry.addData("Robot X", robotPose.x());
        telemetry.addData("Robot Y", robotPose.y());
        telemetry.addData("Shooter 1 Velocity", shooter.getOneShooterVelocity());
        telemetry.addData("Shooter 2 Velocity", shooter.getTwoShooterVelocity());
        telemetry.addData("Robot Heading", Math.toDegrees(robotPose.heading()));
        telemetry.update();
    }

    @Override
    public void stop() {
        OpModeStorage.autonomousEndPose = follower.pose(); //saves your position in that file


        //            follower.manual(powers);
        follower.update();

    }}