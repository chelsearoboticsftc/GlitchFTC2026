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
public class blueAutoTwoShotExperimental extends OpMode{

    private Follower follower;
    private Shooter shooter;
    private intake intake;
    private indexer indexer;



    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(78.5168, 132.9087, 90);
    private final Pose path1 = poseFactory.of(79.4648, 117.7714, 90);
    private final Pose point2Start = poseFactory.of(79.4648, 117.7714, 90);
    private final Pose point2 = poseFactory.of(93.0074, 117.7024, 90);
    private final Pose point3Start = poseFactory.of(93.0074, 117.7024, 0);
    private final Pose point3 = poseFactory.of(92.6057, 133.4244, 0);
    private final Pose point4Start = poseFactory.of(92.6057, 133.4244, 0);
    private final Pose point4 = poseFactory.of(127.8201, 133.6094, 0);
    private final Pose point5Start = poseFactory.of(127.8201, 133.6094, 0);
    private final Pose point5 = poseFactory.of(82.5465, 133.6653, 0);
    private final Pose point6Start = poseFactory.of(82.5465, 133.6653, 0);
    private final Pose point6 = poseFactory.of(82.6677, 7.7494, 270);
    private final Pose point7 = poseFactory.of(82.9037, 34.6327, -90.5029);
    private final Pose point8Start = poseFactory.of(82.9037, 34.6327, 270);
    private final Pose point8 = poseFactory.of(110.3381, 34.7354, 270);
    private final Pose point9 = poseFactory.of(110.696, 50.1032, -91.3339);
    private final Pose point10 = poseFactory.of(127.45, 49.9243, 179.388);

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
        return Paths.line(point5Start, point5).linear(point5Start, point5);
    }

    public Path path6() {
        return Paths.line(point6Start, point6).linear(point6Start, point6);
    }

    public Path path7() {
        return Paths.line(point6, point7).reverseTangent();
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
                instant(()-> shooter.shooter2SetVelocity(1345)),
                waitMs(5000),
                instant(()-> indexer.indexerSetPower(1)),
                instant(()-> shooter.setServoPositionUp()),
                waitMs(5000),
                instant(() -> shooter.shooter1SetVelocity(0)),
                instant(() -> shooter.shooter2SetVelocity(0)),
                instant(()-> shooter.setServoPositionDown()),
                instant(()-> indexer.indexerSetPower(0)),
                follow(follower, path1()),
                follow(follower, path2()),
                follow(follower, path3()),
                instant(() -> intake.setServoPositionDown()),
                waitMs(100),
                instant(() -> intake.intakeSetPower(1)),
                instant(()-> indexer.indexerSetPower(1)),
                waitMs(2000),
                instant(() -> intake.intakeSetPower(0)),
                instant(()-> indexer.indexerSetPower(0)),
                follow(follower, path4()),
                follow(follower, path5()),
                follow(follower, path6()),
                instant(()-> shooter.shooter1SetVelocity(-2850)),
                instant(()-> shooter.shooter2SetVelocity(1250)),
                waitMs(5000),
                instant(()-> indexer.indexerSetPower(1)),
                instant(()-> shooter.setServoPositionUp()),
                waitMs(5000),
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