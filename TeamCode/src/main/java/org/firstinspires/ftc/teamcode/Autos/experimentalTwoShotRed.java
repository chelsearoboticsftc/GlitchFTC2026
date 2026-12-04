package org.firstinspires.ftc.teamcode.Autos;


import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.paths.interpolator.Interpolator;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.OpModeStorage;
import org.firstinspires.ftc.teamcode.Subsystems.Shooter;
import org.firstinspires.ftc.teamcode.Subsystems.indexer;
import org.firstinspires.ftc.teamcode.Subsystems.intake;
import org.firstinspires.ftc.teamcode.pedro.Constants;
//import org.firstinspires.ftc.teamcode.Subsystems.Gate;

@Autonomous
public class experimentalTwoShotRed extends OpMode{

    private Follower follower;
    private Shooter shooter;
    private intake intake;
    private indexer indexer;


    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(62.6365, 7.526, 270);
    private final Pose path1 = poseFactory.of(9.7814, 25.0972, 270);
    private final Pose point2Start = poseFactory.of(9.7814, 25.0972, 270);
    private final Pose point2 = poseFactory.of(9.6647, 11.1532, 270);
    private final Pose point3Start = poseFactory.of(9.6647, 11.1532, 270);
    private final Pose point3 = poseFactory.of(30.6163, 12.175, 270);
    private final Pose point4 = poseFactory.of(30.9303, 119.6153, 124.8128);
    private final Pose point4Segment1Start = poseFactory.of(30.9303, 119.6153, 270);
    private final Pose point4Segment1End = poseFactory.of(30.9303, 119.6153, 270);
    private final Pose point4Segment2Target = poseFactory.of(55, 85, 0);
    private final Pose point5 = poseFactory.of(30.2285, 90.2869, 88.6291);
    private final Pose point6 = poseFactory.of(13.0766, 90.0913, 0);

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
        return Paths.line(point3, point4).heading(Interpolator.piecewise().until(0.999, Interpolator.linear(point4Segment1Start, point4Segment1End)).until(1, Interpolator.facingPoint(point4Segment2Target).reverse()));
    }

    public Path path5() {
        return Paths.line(point4, point5).reverseTangent();
    }

    public Path path6() {
        return Paths.line(point5, point6).constant(point6);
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
                instant(() -> shooter.shooter1SetVelocity(0)),
                instant(() -> shooter.shooter2SetVelocity(0)),
                follow(follower, path1()),
                instant(() -> intake.setServoPositionDown()),
                waitMs(200),
                instant(() -> intake.intakeSetPower(1)),
                instant(()-> indexer.indexerSetPower(1)),
                waitMs(1000),
                follow(follower, path2()  .with(Constants.foresightConfig.maxPathSpeed.at(0.5))),
                waitMs(2000),
                follow(follower, path3()),
                instant(() -> intake.intakeSetPower(0)),
                instant(()-> indexer.indexerSetPower(0)),
                follow(follower, path4()),
                instant(()-> shooter.shooter1SetVelocity(-2850)),
                instant(()-> shooter.shooter2SetVelocity(1515)),
                waitMs(3000),
                instant(()-> indexer.indexerSetPower(1)),
                instant(()-> shooter.setServoPositionUp()),
                waitMs(4000),
                instant(()-> shooter.setServoPositionDown()),
                instant(()-> indexer.indexerSetPower(0)),
                follow(follower, path5()),
                instant(() -> shooter.shooter1SetVelocity(0)),
                instant(() -> shooter.shooter2SetVelocity(0)),
                follow(follower, path6()));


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

