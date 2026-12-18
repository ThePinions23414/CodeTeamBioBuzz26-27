package org.firstinspires.ftc.teamcode.AutoCode;

import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

//import org.firstinspires.ftc.teamcode.pedro.bumbleConstants;
@Disabled
@Autonomous(name = "FlowerFlowerAutoBLUE", group = "Autonomous")
public class FlowerFlowerAutoBLUE extends LinearOpMode {

    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees().rotateAround(70.75,70.75,180);

    private final Pose startShoot1Pos = poseFactory.of(57.5, 8.85, 90);
    private final Pose flowerPrepPick1Pos = poseFactory.of(20, 47, 180);
    private final Pose flowerPrepPick1PosControl1 = poseFactory.of(21, 22, 0);
    private final Pose flowerPick1PosStart = poseFactory.of(20, 47, 180);
    private final Pose flowerPick1Pos = poseFactory.of(17, 47, 180);
    private final Pose shoot2PosStart = poseFactory.of(17, 47, 180);
    private final Pose shoot2Pos = poseFactory.of(60, 132.65, 270);
    private final Pose shoot2PosControl1 = poseFactory.of(13.5, 86.5, 0);
    private final Pose shoot2PosControl2 = poseFactory.of(62, 120, 0);
    private final Pose flowerPrepPick2PosStart = poseFactory.of(60, 132.65, 270);
    private final Pose flowerPrepPick2Pos = poseFactory.of(47, 121.5, 90);
    private final Pose flowerPrepPick2PosControl1 = poseFactory.of(47, 78, 0);
    private final Pose flowerPick2PosStart = poseFactory.of(47, 121.5, 90);
    private final Pose flowerPick2Pos = poseFactory.of(47, 124.5, 90);
    private final Pose shoot3PosStart = poseFactory.of(47, 124.5, 90);
    private final Pose shoot3Pos = poseFactory.of(60, 132.65, 270);
    private final Pose shoot3PosControl1 = poseFactory.of(47, 78, 0);
    private final Pose parkPosStart = poseFactory.of(60, 132.65, 270);
    private final Pose parkPos = poseFactory.of(12, 95, 90);
    private final Pose parkPosControl1 = poseFactory.of(16.3897, 77.0649, 0);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                waitMs(2000),
                follow(follower, flowerPrepPick1Pos()),
                follow(follower, flowerPick1Pos()),
                waitMs(3000),
                follow(follower, shoot2Pos()),
                waitMs(2000),
                follow(follower, flowerPrepPick2Pos()),
                follow(follower, flowerPick2Pos()),
                waitMs(3000),
                follow(follower, shoot3Pos()),
                waitMs(2000),
                follow(follower, parkPos())
        );
    }

    @Override
    public void runOpMode() {
        Scheduler.reset();
        //follower = bumbleConstants.create(hardwareMap);
        follower.setPose(startShoot1Pos);
        follower.update();

        waitForStart();
        schedule(autoRoutine());

        while (opModeIsActive()) {
            follower.update();
            Scheduler.execute();

            telemetry.addData("x", follower.pose().x());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("heading", follower.pose().heading());

            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }

            telemetry.update();
        }
    }

    public Path flowerPrepPick1Pos() {
        return Paths.curve(startShoot1Pos, flowerPrepPick1PosControl1, flowerPrepPick1Pos).linear(startShoot1Pos, flowerPrepPick1Pos);
    }

    public Path flowerPick1Pos() {
        return Paths.line(flowerPick1PosStart, flowerPick1Pos).linear(flowerPick1PosStart, flowerPick1Pos);
    }

    public Path shoot2Pos() {
        return Paths.curve(shoot2PosStart, shoot2PosControl1, shoot2PosControl2, shoot2Pos).linear(shoot2PosStart, shoot2Pos);
    }

    public Path flowerPrepPick2Pos() {
        return Paths.curve(flowerPrepPick2PosStart, flowerPrepPick2PosControl1, flowerPrepPick2Pos).linear(flowerPrepPick2PosStart, flowerPrepPick2Pos);
    }

    public Path flowerPick2Pos() {
        return Paths.line(flowerPick2PosStart, flowerPick2Pos).linear(flowerPick2PosStart, flowerPick2Pos);
    }

    public Path shoot3Pos() {
        return Paths.curve(shoot3PosStart, shoot3PosControl1, shoot3Pos).linear(shoot3PosStart, shoot3Pos);
    }

    public Path parkPos() {
        return Paths.curve(parkPosStart, parkPosControl1, parkPos).linear(parkPosStart, parkPos);
    }
}
