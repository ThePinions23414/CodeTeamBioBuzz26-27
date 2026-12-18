package org.firstinspires.ftc.teamcode.AutoCode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class FlywheelLogic {
    DcMotorEx shooter;
    DcMotor intake;
    Servo wedge;
    Servo gate;
    Servo PTO;
    Servo hood;

    double velocity;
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

    public void init(HardwareMap hwMap) {
        shooter = hwMap.get(DcMotorEx.class, "shooter");
        intake = hwMap.get(DcMotor.class, "intake");
        wedge = hwMap.get(Servo.class, "wedge");
        gate = hwMap.get(Servo.class, "gate");
        PTO = hwMap.get(Servo.class, "PTO");
        hood = hwMap.get(Servo.class, "hood");

        intake.setDirection(DcMotorSimple.Direction.REVERSE);
        shooter.setDirection(DcMotorSimple.Direction.REVERSE);
        shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }
}
