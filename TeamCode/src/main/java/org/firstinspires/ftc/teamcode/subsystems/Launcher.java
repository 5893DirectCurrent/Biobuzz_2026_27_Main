package org.firstinspires.ftc.teamcode.subsystems;

import static com.pedropathing.ivy.commands.Commands.infinite;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.behaviors.EndCondition;
import com.pedropathing.ivy.commands.Commands;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.Robot.Robot;

public class Launcher {
    public DcMotor flywheelL = null;
    public DcMotor flywheelR = null;
    public CRServo transfer1;
    public CRServo transfer2;
    //public Limelight3A limeLight;
    public boolean activated = false;
    public double shootPow = .5;

    public Launcher(Robot robot) {
        flywheelL = robot.hardwareMap.get(DcMotor.class, "FlywheelLeft");
        flywheelR = robot.hardwareMap.get(DcMotor.class, "FlywheelRight");
        transfer1 = robot.hardwareMap.get(CRServo.class, "TransferServo1");
        transfer2 = robot.hardwareMap.get(CRServo.class, "TransferServo2");

        //limeLight = robot.hardwareMap.get(Limelight3A.class, "LimeLight");
    }

    private void setPower(double power) {
        flywheelL.setPower(power);
        flywheelR.setPower(power);
    }

    public void runTransfer(double power2) {
        transfer1.setPower(power2);
        transfer2.setPower(power2);
    }

    public void on() {
        activated = true;
    }

    public void off() {
        activated = false;
    }

    public void positivePow() {
        shootPow += .1;
    }

    public void negativePow() {
        shootPow -= .1;
    }

    public Command periodic() {
        return infinite(() -> {
            if(activated) {
                setPower(shootPow);
                runTransfer(1);
            } else {
                setPower(0);
                runTransfer(0);
            }
        });
    }
}



