package org.firstinspires.ftc.teamcode.Kaitlyn;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;

public class FlywheelLogic {

    DcMotorEx shooter;
    Servo gate;
    Servo PTO;
    Servo hood;
    Servo wedge;
    DcMotor intake;
    double P = 65;
    double F = 13.3;
    double targetVelocity = 0;
    double PTO_engaged = 0.41;
    double PTO_disengaged = 0.21;
    double gate_closedPosition = 0;
    double gate_openPosition = 0.17;
    double hoodAngle = 0.68;
    double wedge_downPosition = 0.03;
    double wedge_intakePosition = 0.4;
    double wedge_shootPosition = 0.35;


    public void init(HardwareMap hwMap){
        shooter = hwMap.get(DcMotorEx.class,"shooter");
        gate = hwMap.get(Servo.class, "gate");
        PTO = hwMap.get(Servo.class, "PTO");
        hood = hwMap.get(Servo.class, "hood");
        wedge = hwMap.get(Servo.class, "wedge");
        intake = hwMap.get(DcMotor.class, "intake");

        shooter.setDirection(DcMotorSimple.Direction.REVERSE);
        intake.setDirection(DcMotorSimple.Direction.REVERSE);

        shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, 0, 0, F);
        shooter.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);

        PTO.setPosition(PTO_disengaged);
        gate.setPosition(gate_closedPosition);
        hood.setPosition(hoodAngle);
        wedge.setPosition(wedge_shootPosition);

    }
    public void setVelocity(double velocity){
        targetVelocity = velocity;
        shooter.setVelocity(velocity);
    }

    public boolean isAtSpeed() {
        return targetVelocity > 0 && Math.abs(targetVelocity - shooter.getVelocity()) <= 50;
    }

    public void shootBalls(){
        PTO.setPosition(PTO_engaged);
        gate.setPosition(gate_openPosition);
        intake.setPower(0.8);
    }

    public void stopShooting(){
        PTO.setPosition(PTO_disengaged);
        gate.setPosition(gate_closedPosition);
        intake.setPower(0);
        targetVelocity = 0;
        shooter.setVelocity(0);
    }


}
