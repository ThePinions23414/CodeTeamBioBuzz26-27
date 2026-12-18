package org.firstinspires.ftc.teamcode.AutoCode;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.race;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.pedro.bumbleConstants2;

@Autonomous
public class AutoWithBeltonRED extends OpMode {

    FlywheelIntakeLogic flywheelIntakeLogic = new FlywheelIntakeLogic();

    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees().rotateAround(70.75,70.75,180);

    private final Pose start = poseFactory.of(63.5, 133.2565, 270);
    private final Pose path1 = poseFactory.of(46.6143, 120.1575, 90);
    private final Pose path1Control1 = poseFactory.of(57.7291, 119.0147, 0);
    private final Pose point2Start = poseFactory.of(46.6143, 120.1575, 90);
    private final Pose point2 = poseFactory.of(46.6143, 127.6575, 90);
    private final Pose point3Start = poseFactory.of(46.6143, 127.6575, 90);
    private final Pose point3 = poseFactory.of(46.6143, 120.5231, 90);
    private final Pose point4Start = poseFactory.of(46.6143, 120.5231, 90);
    private final Pose point4 = poseFactory.of(62.0894, 131.4935, 270);
    private final Pose point5Start = poseFactory.of(62.0894, 131.4935, 270);
    private final Pose point5 = poseFactory.of(10, 20, 270);
    private final Pose point5Control1 = poseFactory.of(5.1235, 91.764, 0);
    private final Pose point5Control2 = poseFactory.of(37.0518, 23.6698, 0);
    private final Pose point6Start = poseFactory.of(10, 20, 270);
    private final Pose point6 = poseFactory.of(10, 11, 270);
    private final Pose point7Start = poseFactory.of(10, 11, 270);
    private final Pose point7 = poseFactory.of(54, 10, 90);
    private final Pose point7Control1 = poseFactory.of(35.465, 27.3045, 0);
    private final Pose point8Start = poseFactory.of(54, 10, 90);
    private final Pose point8 = poseFactory.of(11.45, 92, 90);
    private final Pose point8Control1 = poseFactory.of(12.9192, 39.8797, 0);


    public Path path1() {
        return Paths.curve(start, path1Control1, path1).linear(start, path1);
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
        return Paths.curve(point5Start, point5Control1, point5Control2, point5).linear(point5Start, point5);
    }

    public Path path6() {
        return Paths.line(point6Start, point6).linear(point6Start, point6);
    }

    public Path path7() {
        return Paths.curve(point7Start, point7Control1, point7).linear(point7Start, point7);
    }

    public Path path8() {
        return Paths.curve(point8Start, point8Control1, point8).linear(point8Start, point8);
    }



//        public Command decide(){
//            return conditional(() -> flywheelIntakeLogic.isTipped(),
//                    sequential(follow(follower, shootFlowerPath2()),
//                            follow(follower, shootPath()),
//                            waitUntil(() -> flywheelIntakeLogic.isAtSpeed()),
//                            instant(() -> flywheelIntakeLogic.shootBalls()),
//                            waitMs(2000),
//                            instant(() -> flywheelIntakeLogic.stopShooting()),
//                            follow(follower, shoot2FlowerPath()),
//                            instant(() -> flywheelIntakeLogic.wedgeDown()),
//                            instant(() -> flywheelIntakeLogic.intakeBalls()),
//                            waitMs(1000)),
//
//                    sequential(instant(() -> flywheelIntakeLogic.shootBalls()),
//                            waitMs(2000),
//                            instant(() -> flywheelIntakeLogic.stopShooting()),
//                            parallel(follow(follower, shootFlowerPath()),
//                                    sequential(waitMs(1000),
//                                            instant(() -> flywheelIntakeLogic.wedgeDown()),
//                                            instant(() -> flywheelIntakeLogic.intakeBalls())))
//                    )
//
//
//            );
//        }

        // Autonomous routine
        public Command autoRoutine() {
            return sequential(

                    instant(() -> flywheelIntakeLogic.holdTurret()),
                    instant(() -> flywheelIntakeLogic.setVelocity(1330)),
                    waitUntil(() -> flywheelIntakeLogic.isAtSpeed()),
                    waitUntil(() -> flywheelIntakeLogic.hasBeenTipped()),
                    instant(() -> flywheelIntakeLogic.shootBalls()),
                    waitMs(2000),
                    instant(() -> flywheelIntakeLogic.stopShooting()),
                    race(follow(follower, path1()), waitMs(3000)),
                    instant(() -> flywheelIntakeLogic.wedgeDown()),
                    instant(() -> flywheelIntakeLogic.intakeBalls()),
                    waitMs(1000),
                    race(follow(follower, path2()), waitMs(2000)),
                    waitMs(2500),
                    instant(() -> flywheelIntakeLogic.stopIntake()),
                    follow(follower, path3()),
                    parallel(follow(follower, path4()),
                            instant(() -> flywheelIntakeLogic.wedgeUp()),
                            //instant(() -> flywheelIntakeLogic.stopIntake()),
                            instant(() -> flywheelIntakeLogic.setVelocity2(1340))
                    ),
                    waitUntil(() -> flywheelIntakeLogic.isAtSpeed()),
                    instant(() -> flywheelIntakeLogic.shootBalls()),
                    waitMs(2000),
                    instant(() -> flywheelIntakeLogic.stopShooting()),
                    follow(follower, path5()),
                    instant(() -> flywheelIntakeLogic.intakeBalls()),
                    race(follow(follower, path6()), waitMs(1000)),
                    waitMs(2000),
                    parallel(follow(follower, path7()),
                            instant(() -> flywheelIntakeLogic.setVelocity2(1330)),
                            sequential(waitMs(1250),
                                    instant(() -> flywheelIntakeLogic.stopIntake())

                            )
                    ),
                    waitUntil(() -> flywheelIntakeLogic.isAtSpeed()),
                    instant(() -> flywheelIntakeLogic.shootBalls()),
                    waitMs(2000),
                    instant(() -> flywheelIntakeLogic.stopShooting()),
                    follow(follower, path8())

            );
        }

    @Override
    public void init() {
        Scheduler.reset();

        flywheelIntakeLogic.init(hardwareMap);
        flywheelIntakeLogic.limelightStart();
        flywheelIntakeLogic.setPipeline(2);

        follower = bumbleConstants2.create(hardwareMap);
        follower.setPose(start);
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
