package org.firstinspires.ftc.teamcode.Kaitlyn;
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


@Disabled
@Autonomous
 public class TestAuto extends OpMode {

     private Follower follower;
     private final PoseFactory poseFactory = PoseFactory.degrees(); //.rotateAround(70.75,70.75,180);


     private final Pose startPose = poseFactory.of(24, 24, 0);
     private final Pose scorePose = poseFactory.of(48, 48, 90);
     private final Pose parkPose = poseFactory.of(72, 48, 90);

     private Path startToScore() {
         return line(startPose, scorePose).linear(startPose, scorePose);
     }

     private Path park(){
         return line(scorePose, parkPose).linear(scorePose, parkPose);
     }

     private Command autoRoutine() {
         return sequential(
                 follow(follower, startToScore()),
                 // Add mechanism commands here.
                 follow(follower, park())
         );
     }

        @Override
        public void init() {
            Scheduler.reset();

            //follower = bumbleConstants.create(hardwareMap);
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

