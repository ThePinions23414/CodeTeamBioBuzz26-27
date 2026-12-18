package org.firstinspires.ftc.teamcode.AutoCode;

import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

//import org.firstinspires.ftc.teamcode.pedro.bumbleConstants;
@Disabled
@Autonomous(name = "GardenCloseFlowerAutoBLUE", group = "Autonomous")
public class GardenCloseFlowerAutoBLUE extends LinearOpMode {

    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees().rotateAround(70.75,70.75,180);

    private final Pose startShoot1Pos = poseFactory.of(57.5, 8.85, 90);
    private final Pose gardenPickPos = poseFactory.of(7.75, 9.5, 270);
    private final Pose gardenPickPosControl1 = poseFactory.of(20, 22, 0);
    private final Pose shoot2PosStart = poseFactory.of(7.75, 9.5, 270);
    private final Pose shoot2Pos = poseFactory.of(59.0195, 132.8129, 270);
    private final Pose shoot2PosControl1 = poseFactory.of(32.5, 48, 0);
    private final Pose shoot2PosControl2 = poseFactory.of(14.5, 120, 0);
    private final Pose shoot2PosControl3 = poseFactory.of(62, 120, 0);
    private final Pose flowerPrepPickPosStart = poseFactory.of(59.0195, 132.8129, 270);
    private final Pose flowerPrepPickPos = poseFactory.of(20, 47, 180);
    private final Pose flowerPrepPickPosControl1 = poseFactory.of(20, 88, 0);
    private final Pose flowerPickPosStart = poseFactory.of(20, 47, 180);
    private final Pose flowerPickPos = poseFactory.of(17, 47, 180);
    private final Pose shoot3PosStart = poseFactory.of(17, 47, 180);
    private final Pose shoot3Pos = poseFactory.of(59, 132.5, 270);
    private final Pose shoot3PosControl1 = poseFactory.of(19, 102.5, 0);
    private final Pose shoot3PosControl2 = poseFactory.of(56.5, 114.5, 0);
    private final Pose parkPosStart = poseFactory.of(59, 132.5, 270);
    private final Pose parkPos = poseFactory.of(12, 95, 90);
    private final Pose parkPosControl1 = poseFactory.of(38, 91, 0);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                waitMs(2000),
                follow(follower, gardenPickPos()),
                waitMs(2500),
                follow(follower, shoot2Pos()),
                waitMs(2000),
                follow(follower, flowerPrepPickPos()),
                follow(follower, flowerPickPos()),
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

    public Path gardenPickPos() {
        return Paths.curve(startShoot1Pos, gardenPickPosControl1, gardenPickPos).linear(startShoot1Pos, gardenPickPos);
    }

    public Path shoot2Pos() {
        return Paths.curve(shoot2PosStart, shoot2PosControl1, shoot2PosControl2, shoot2PosControl3, shoot2Pos).linear(shoot2PosStart, shoot2Pos);
    }

    public Path flowerPrepPickPos() {
        return Paths.curve(flowerPrepPickPosStart, flowerPrepPickPosControl1, flowerPrepPickPos).linear(flowerPrepPickPosStart, flowerPrepPickPos);
    }

    public Path flowerPickPos() {
        return Paths.line(flowerPickPosStart, flowerPickPos).linear(flowerPickPosStart, flowerPickPos);
    }

    public Path shoot3Pos() {
        return Paths.curve(shoot3PosStart, shoot3PosControl1, shoot3PosControl2, shoot3Pos).linear(shoot3PosStart, shoot3Pos);
    }

    public Path parkPos() {
        return Paths.curve(parkPosStart, parkPosControl1, parkPos).linear(parkPosStart, parkPos);
    }
}
