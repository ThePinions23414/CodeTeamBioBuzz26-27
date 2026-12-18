package org.firstinspires.ftc.teamcode.AutoCode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;
@Disabled
@Autonomous
public class BumbleShootAuto extends LinearOpMode {

    ElapsedTime timer = new ElapsedTime();

    DcMotor fL;
    DcMotor bL;
    DcMotor fR;
    DcMotor bR;
    DcMotorEx shooter;
    Servo gate;
    DcMotor intake;
    Servo wedge;
    Servo PTO;
    Servo hood;
    double P;
    double F;
    double PTO_engaged;
    double PTO_disengaged;
    double gate_closedPosition;
    double gate_openPosition;
    double wedge_downPosition;
    double wedge_intakePosition;
    double wedge_shootPosition;
    double hoodAngle;

    double velocity;
    boolean readyToMove;
    int readyToReset;

    @Override
    public void runOpMode() throws InterruptedException {


        velocity = 1475;
        readyToMove = false;
        readyToReset = 0;

        fL = hardwareMap.get(DcMotor.class, "frontLeft");
        bL = hardwareMap.get(DcMotor.class, "backLeft");
        fR = hardwareMap.get(DcMotor.class, "frontRight");
        bR = hardwareMap.get(DcMotor.class, "backRight");
        shooter = hardwareMap.get(DcMotorEx.class, "shooter");
        gate = hardwareMap.get(Servo.class,"gate");
        intake = hardwareMap.get(DcMotor.class, "intake");
        wedge = hardwareMap.get(Servo.class,"wedge");
        PTO = hardwareMap.get(Servo.class, "PTO");
        hood = hardwareMap.get(Servo.class, "hood");

        intake.setDirection(DcMotorSimple.Direction.REVERSE);
        shooter.setDirection(DcMotorSimple.Direction.REVERSE);
        shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        fL.setDirection(DcMotorSimple.Direction.REVERSE);
        bL.setDirection(DcMotorSimple.Direction.REVERSE);

        fL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        fR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        bL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        bR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        P = 65;
        F = 13.3;
        PTO_engaged = 0.41;
        PTO_disengaged = 0.21;
        gate_closedPosition = 0;
        gate_openPosition = 0.17;
        hoodAngle = 0.68; // previously was 0.65, all the way down is 0.69, all the way up is 0.15
        wedge_downPosition = 0.03;
        wedge_intakePosition = 0.4;
        wedge_shootPosition = 0.35;

        waitForStart();
        timer.reset();
        gate.setPosition(gate_closedPosition);
        hood.setPosition(hoodAngle);
        PTO.setPosition(PTO_engaged);
        wedge.setPosition(wedge_shootPosition);

        if (isStopRequested()) {
            return;
        }

        if (opModeIsActive()) {
            PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, 0, 0, F);
            shooter.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
            shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

            shooter.setVelocity(velocity);
            PTO.setPosition(PTO_engaged);




            while (opModeIsActive()) {


                if (shooter.getVelocity() > velocity - 50 && shooter.getVelocity() < velocity + 50 && !readyToMove) {
                    if (readyToReset == 0){
                        timer.reset();
                        readyToReset = 1;
                    }
                    gate.setPosition(gate_openPosition);
                    intake.setPower(1);
                    if(timer.seconds() > 5){
                        readyToMove = true;
                    }
                }

                if (readyToMove){
                    intake.setPower(0);
                    gate.setPosition(gate_closedPosition);
                    PTO.setPosition(PTO_disengaged);
                    wedge.setPosition(wedge_intakePosition);
                    shooter.setVelocity(0);
                    bL.setPower(0.5);
                    bR.setPower(0.5);
                    fL.setPower(0.5);
                    fR.setPower(0.5);
                    sleep(250);
                    bL.setPower(0);
                    bR.setPower(0);
                    fL.setPower(0);
                    fR.setPower(0);

                    bL.setPower(0.5);
                    bR.setPower(-0.5);
                    fL.setPower(-0.5);
                    fR.setPower(0.5);
                    sleep(1000);
                    bL.setPower(0);
                    bR.setPower(0);
                    fL.setPower(0);
                    fR.setPower(0);

                    bL.setPower(0.5);
                    bR.setPower(0.5);
                    fL.setPower(0.5);
                    fR.setPower(0.5);
                    sleep(1850);
                    bL.setPower(0);
                    bR.setPower(0);
                    fL.setPower(0);
                    fR.setPower(0);

                    bL.setPower(0.5);
                    bR.setPower(-0.5);
                    fL.setPower(-0.5);
                    fR.setPower(0.5);
                    sleep(400);
                    bL.setPower(0);
                    bR.setPower(0);
                    fL.setPower(0);
                    fR.setPower(0);

                    readyToMove = false;
                }

            }

        }

    }


}
