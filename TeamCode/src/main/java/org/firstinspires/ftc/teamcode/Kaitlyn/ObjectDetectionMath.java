package org.firstinspires.ftc.teamcode.Kaitlyn;

import com.pedropathing.math.Pose;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;

public class ObjectDetectionMath {

    double cameraAngle = -30;
    double cameraHeight = 14;
    double pollenRadius = 1.4;

    double distance = 0;
    double ty = 0;
    double tx = 0;
    double xDistance = 0;
    double yDistance = 0;
    double totalAngleRadians;

    double currentXPose = 0;
    double currentYPose = 0;
    double currentHeading = 0;

    double newXPose = currentXPose + xDistance;
    double newYPose = currentYPose + yDistance;
    double newHeading = currentHeading + tx;


    public double calculateDistance(Limelight3A limelight){
        LLResult result = limelight.getLatestResult();

        if (result == null || !result.isValid()) {
            return -1.0;
        }

        ty = result.getTy();
        totalAngleRadians = Math.toRadians(cameraAngle + ty);


        return distance = (pollenRadius - cameraHeight) / Math.tan(totalAngleRadians);
    }

    public void updateRobotPose(Pose robotPose) {
        currentXPose = robotPose.x();
        currentYPose = robotPose.y();
        currentHeading = robotPose.heading();
    }

    public void calculateXandYDistance(){
        xDistance = Math.sin(currentHeading) * distance;
        yDistance = Math.cos(currentHeading) * distance;
    }

}
