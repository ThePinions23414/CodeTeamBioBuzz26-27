package org.firstinspires.ftc.teamcode.Kaitlyn;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.pedropathing.follower.Follower;
//import org.firstinspires.ftc.teamcode.pedro.bumbleConstants;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import static com.pedropathing.api.Paths.*;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.pedropathing.ivy.Command;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.commands.Commands.*;


@Disabled
@Autonomous
public class ObjectDetectionTestAuto extends OpMode {

    private Limelight3A limelight;

    ObjectDetectionMath visionMath = new ObjectDetectionMath();
    FlywheelLogic flywheelLogic = new FlywheelLogic();

    private Follower follower;
    private final PoseFactory poseFactory = PoseFactory.degrees(); //.rotateAround(70.75,70.75,180); for blueAuto


    private final Pose startPose = poseFactory.of(54, 8.75, 90);
    private final Pose controlPose = poseFactory.of(12.25, 36, 90);
    private final Pose parkPose = poseFactory.of(11.45, 92, 90);

    private Path park() {
        return curve(startPose, controlPose, parkPose).linear(startPose, parkPose);
    }

    private Command autoRoutine() {
        return sequential(
                instant(() -> flywheelLogic.setVelocity(1475)),
                waitUntil(() -> flywheelLogic.isAtSpeed()),

                instant(() -> flywheelLogic.shootBalls()),
                waitMs(5000),

                instant(() -> flywheelLogic.stopShooting()),
                follow(follower, park())

        );
    }

    @Override
    public void init() {
        Scheduler.reset();

        flywheelLogic.init(hardwareMap);

        //follower = bumbleConstants.create(hardwareMap);
        follower.setPose(startPose);
        follower.update();

        limelight = hardwareMap.get(Limelight3A.class, "limelight");
        limelight.pipelineSwitch(0);
        limelight.start();

    }
    @Override
    public void start() {
        schedule(autoRoutine());

    }
    @Override
    public void loop() {
        follower.update();
        Scheduler.execute();
        Pose currentPose = follower.pose();
        visionMath.updateRobotPose(follower.pose());
        double distance = visionMath.calculateDistance(limelight);

        telemetry.addData("distance", distance);
        telemetry.addData("Robot X (in)", "%.2f", currentPose.x());
        telemetry.addData("Robot Y (in)", "%.2f", currentPose.y());
        telemetry.addData("Robot Heading (deg)", "%.1f", Math.toDegrees(currentPose.heading()));

        telemetry.update();

    }
}

