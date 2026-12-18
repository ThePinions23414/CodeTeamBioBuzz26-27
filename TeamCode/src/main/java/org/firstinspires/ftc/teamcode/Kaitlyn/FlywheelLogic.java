package org.firstinspires.ftc.teamcode.Kaitlyn;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;

public class FlywheelLogic {

    DcMotorEx lShooter;
    DcMotorEx rShooter;
    Servo gate;
    Servo PTO;
    Servo hood;
    Servo wedge;
    DcMotorEx intake;
    double P = 20;
    double F = 15.2;
    double targetVelocity = 0;
    double PTO_engaged = 0.56;
    double PTO_disengaged = 0.41;
    double gate_closedPosition = 0;
    double gate_openPosition = 0.17;
    double hoodAngle = 0.75;
    double wedge_downPosition = 0.04;
    double wedge_intakePosition = 0.57;
    double wedge_shootPosition = 0.41;




    public void init(HardwareMap hwMap){
        lShooter = hwMap.get(DcMotorEx.class,"lShooter");
        rShooter = hwMap.get(DcMotorEx.class,"rShooter");
        gate = hwMap.get(Servo.class, "gate");
        PTO = hwMap.get(Servo.class, "PTO");
        hood = hwMap.get(Servo.class, "hood");
        wedge = hwMap.get(Servo.class, "wedge");
        intake = hwMap.get(DcMotorEx.class, "intake");

        rShooter.setDirection(DcMotorSimple.Direction.REVERSE);
        intake.setDirection(DcMotorSimple.Direction.REVERSE);

        lShooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rShooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        intake.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, 0, 0, F);
        lShooter.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
        rShooter.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);

        PTO.setPosition(PTO_disengaged);
        gate.setPosition(gate_closedPosition);
        hood.setPosition(hoodAngle);
        wedge.setPosition(wedge_intakePosition);

    }
    public void setVelocity(double velocity){
        targetVelocity = velocity;
        lShooter.setVelocity(velocity);
        rShooter.setVelocity(velocity);
        wedge.setPosition(wedge_shootPosition);

    }

    public boolean isAtSpeed() {
        return targetVelocity > 0 && Math.abs(targetVelocity - rShooter.getVelocity()) <= 50;
    }

    public void shootBalls(){
        PTO.setPosition(PTO_engaged);
        gate.setPosition(gate_openPosition);
        intake.setVelocity(1900);
    }

    public void stopShooting(){
        PTO.setPosition(PTO_disengaged);
        gate.setPosition(gate_closedPosition);
        wedge.setPosition(wedge_intakePosition);
        intake.setVelocity(0);
        targetVelocity = 0;
        lShooter.setVelocity(0);
        rShooter.setVelocity(0);
    }


}
