package org.firstinspires.ftc.teamcode.AutoCode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.pedropathing.follower.Follower;
import org.firstinspires.ftc.teamcode.pedro.bumbleConstants2;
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

@Autonomous
public class ShootParkBLUE extends OpMode {

    FlywheelIntakeLogic flywheelIntakeLogic = new FlywheelIntakeLogic();

    private Follower follower;
    private final PoseFactory poseFactory = PoseFactory.degrees().rotateAround(70.75,70.75,180);


    private final Pose startPose = poseFactory.of(54, 8.75, 90);
    private final Pose controlPose = poseFactory.of(12.25, 36, 0);
    private final Pose parkPose = poseFactory.of(11.45, 92, 90);

    private Path park() {
        return curve(startPose, controlPose, parkPose).linear(startPose, parkPose);
    }


    private Command autoRoutine() {
        return sequential(
                instant(() -> flywheelIntakeLogic.setVelocity(1330)),
                waitUntil(() -> flywheelIntakeLogic.isAtSpeed()),

                instant(() -> flywheelIntakeLogic.shootBalls()),
                waitMs(5000),

                instant(() -> flywheelIntakeLogic.stopShooting()),
                follow(follower, park())


        );
    }

    @Override
    public void init() {
        Scheduler.reset();

        flywheelIntakeLogic.init(hardwareMap);

        follower = bumbleConstants2.create(hardwareMap);
        follower.setPose(startPose);
        follower.update();

    }
    @Override
    public void start() {
        schedule(autoRoutine());

    }
    @Override
    public void loop() {
        follower.update();
        Scheduler.execute();
    }
}


