package org.firstinspires.ftc.teamcode.PinionsLibrary;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.Utility;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

@Utility
public class FlywheelTuner extends OpMode {
    public DcMotorEx rShooter;
    public DcMotorEx lShooter;

    public double highVelocity = 1330;
    public double lowVelocity = 300;

    public double targetVelocity = highVelocity;

    double P = 0;
    double F = 0;

    double[] stepSizes = {10.0, 1.0, 0.1, 0.01, 0.001, 0.0001, 0.00001, 0.000001};

    int stepIndex = 1;

    @Override
    public void init() {
        rShooter = hardwareMap.get(DcMotorEx.class, "rShooter");
        lShooter = hardwareMap.get(DcMotorEx.class, "lShooter");
        rShooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        lShooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P,0,0,F);
        rShooter.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
        lShooter.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
        rShooter.setDirection(DcMotorSimple.Direction.REVERSE);

    }

    @Override
    public void loop() {
        if (gamepad1.yWasPressed()) {
            if (targetVelocity == highVelocity) {
                targetVelocity = lowVelocity;
            } else {
                targetVelocity = highVelocity;
            }
        }

        if (gamepad1.bWasPressed()) {
            stepIndex = (stepIndex + 1) % stepSizes.length;
        }

        if (gamepad1.dpadLeftWasPressed()) {
            F -= stepSizes[stepIndex];
        }

        if (gamepad1.dpadRightWasPressed()) {
            F += stepSizes[stepIndex];
        }

        if (gamepad1.dpadDownWasPressed()) {
            P -= stepSizes[stepIndex];
        }

        if (gamepad1.dpadUpWasPressed()) {
            P += stepSizes[stepIndex];
        }

        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P,0,0,F);
        rShooter.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
        lShooter.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);

        rShooter.setVelocity(targetVelocity);
        lShooter.setVelocity(targetVelocity);

        double velocity = rShooter.getVelocity();
        double error = targetVelocity - velocity;

        telemetry.addData("Target Velocity: ", targetVelocity);
        telemetry.addData("Current Velocity: ", "%.2f", velocity);
        telemetry.addData("Error", "%.2f", error);
        telemetry.addLine("----------------------------");
        telemetry.addData("Tuning P: ", "%.4f (D-Pad U/D)", P);
        telemetry.addData("Tuning F: ", "%.4f (D-Pad R/L)", F);
        telemetry.addData("Step Size: ", "%.4f (B Button", stepSizes[stepIndex]);
        telemetry.update();

    }
}
