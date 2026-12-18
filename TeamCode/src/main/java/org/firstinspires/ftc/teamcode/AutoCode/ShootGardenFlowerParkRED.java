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
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.AutoCode.FlywheelIntakeLogic;
import org.firstinspires.ftc.teamcode.pedro.bumbleConstants2;
@Disabled
@Autonomous
public class ShootGardenFlowerParkRED extends OpMode {

    FlywheelIntakeLogic flywheelIntakeLogic = new FlywheelIntakeLogic();

    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose startPos = poseFactory.of(54, 8.75, 90);
    private final Pose shootGardenPath = poseFactory.of(10, 20, 270);
    private final Pose shootGardenPathControl1 = poseFactory.of(31.8929, 21.4495, 0);
    private final Pose gardenPathStart = poseFactory.of(10, 20, 270);
    private final Pose gardenPath = poseFactory.of(10, 12, 270);
    private final Pose gardenShootPathStart = poseFactory.of(10, 12, 270);
    private final Pose gardenShootPath = poseFactory.of(54, 10, 90);
    private final Pose gardenShootPathControl1 = poseFactory.of(31.8376, 21.1841, 0);
    private final Pose shootFlowerPathStart = poseFactory.of(54, 10, 90);
    private final Pose shootFlowerPath = poseFactory.of(46.6143, 120.1575, 90);
    private final Pose shootFlowerPathControl1 = poseFactory.of(59.1299, 46.547, 0);
    private final Pose shootFlowerPathControl2 = poseFactory.of(67.56, 121.71, 0);
    private final Pose forwardPathStart = poseFactory.of(46.6143, 120.1575, 90);
    private final Pose forwardPath = poseFactory.of(46.6143, 128.6575, 90);
    private final Pose backupPathStart = poseFactory.of(46.6143, 128.6575, 90);
    private final Pose backupPath = poseFactory.of(46.6143, 120.5231, 90);
    private final Pose flowerShootPathStart = poseFactory.of(46.6143, 120.5231, 90);
    private final Pose flowerShootPath = poseFactory.of(62.0894, 131.4935, 270);
    private final Pose shootParkPathStart = poseFactory.of(62.0894, 131.4935, 270);
    private final Pose shootParkPath = poseFactory.of(11.45, 92, 90);
//    private final Pose shootParkPath = poseFactory.of(11.45, 122, 90);
    private final Pose shootParkPathControl1 = poseFactory.of(39.763, 90.5285, 0);
//    private final Pose shootParkPathControl1 = poseFactory.of(58.38, 111.55, 0);

    public Path shootGardenPath() {
        return Paths.curve(startPos, shootGardenPathControl1, shootGardenPath).linear(startPos, shootGardenPath);
    }

    public Path gardenPath() {
        return Paths.line(gardenPathStart, gardenPath).linear(gardenPathStart, gardenPath);
    }

    public Path gardenShootPath() {
        return Paths.curve(gardenShootPathStart, gardenShootPathControl1, gardenShootPath).linear(gardenShootPathStart, gardenShootPath);
    }

    public Path shootFlowerPath() {
        return Paths.curve(shootFlowerPathStart, shootFlowerPathControl1, shootFlowerPathControl2, shootFlowerPath).linear(shootFlowerPathStart, shootFlowerPath);
    }

    public Path forwardPath() {
        return Paths.line(forwardPathStart, forwardPath).linear(forwardPathStart, forwardPath);
    }

    public Path backupPath() {
        return Paths.line(backupPathStart, backupPath).linear(backupPathStart, backupPath);
    }

    public Path flowerShootPath() {
        return Paths.line(flowerShootPathStart, flowerShootPath).linear(flowerShootPathStart, flowerShootPath);
    }

    public Path shootParkPath() {
        return Paths.curve(shootParkPathStart, shootParkPathControl1, shootParkPath).linear(shootParkPathStart, shootParkPath);
    }

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                instant(() -> flywheelIntakeLogic.holdTurret()),
                instant(() -> flywheelIntakeLogic.setVelocity(1330)),
                waitUntil(() -> flywheelIntakeLogic.isAtSpeed()),
                instant(() -> flywheelIntakeLogic.shootBalls()),
                waitMs(2000),
                instant(() -> flywheelIntakeLogic.stopShooting()),
                race(follow(follower, shootGardenPath()), waitMs(3000)),
                instant(() -> flywheelIntakeLogic.intakeBalls()),
                race(follow(follower, gardenPath()), waitMs(1000)),
                waitMs(2000),
                parallel(follow(follower, gardenShootPath()),
                        instant(() -> flywheelIntakeLogic.setVelocity(1330)),
                        sequential(waitMs(1250),
                                instant(() -> flywheelIntakeLogic.stopIntake())

                        )
                ),
                waitUntil(() -> flywheelIntakeLogic.isAtSpeed()),
                instant(() -> flywheelIntakeLogic.shootBalls()),
                waitMs(2000),
                instant(() -> flywheelIntakeLogic.stopShooting()),
                parallel(follow(follower, shootFlowerPath()),
                        sequential(waitMs(1000),
                                instant(() -> flywheelIntakeLogic.wedgeDown()),
                                instant(() -> flywheelIntakeLogic.intakeBalls()))

                        ),
                follow(follower, forwardPath()),
                waitMs(2500),
                instant(() -> flywheelIntakeLogic.stopIntake()),
                follow(follower, backupPath()),
                parallel(follow(follower, flowerShootPath()),
                        instant(() -> flywheelIntakeLogic.wedgeUp()),
                        //instant(() -> flywheelIntakeLogic.stopIntake()),
                        instant(() -> flywheelIntakeLogic.setVelocity(1330))
                        ),
                waitUntil(() -> flywheelIntakeLogic.isAtSpeed()),
                instant(() -> flywheelIntakeLogic.shootBalls()),
                waitMs(2000),
                instant(() -> flywheelIntakeLogic.stopShooting()),
                follow(follower, shootParkPath())

        );
    }

    @Override
    public void init() {
        Scheduler.reset();

        flywheelIntakeLogic.init(hardwareMap);

        follower = bumbleConstants2.create(hardwareMap);
        follower.setPose(startPos);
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
