package org.firstinspires.ftc.teamcode.subsystems;

import static com.pedropathing.ivy.commands.Commands.infinite;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.Robot.Robot;

public class Launcher {
    Robot robot;
    public DcMotor flywheelL;
    public DcMotor flywheelR;
    public CRServo transfer1;
    public CRServo transfer2;
    //public Limelight3A limeLight;
    public boolean shooting = false;
    public double shootPow = .7;

    public double goalDist() {
        return Math.sqrt(
                Math.pow((robot.drivetrain.goalX - robot.follower.pose().x()), 2) +
                        Math.pow((robot.drivetrain.goalY - robot.follower.pose().y()), 2)
        );
    }

    public Launcher(Robot robot) {
        flywheelL = robot.hardwareMap.get(DcMotor.class, "FlywheelLeft");
        flywheelR = robot.hardwareMap.get(DcMotor.class, "FlywheelRight");
        transfer1 = robot.hardwareMap.get(CRServo.class, "TransferServo1");
        transfer2 = robot.hardwareMap.get(CRServo.class, "TransferServo2");

        flywheelL.setDirection(DcMotor.Direction.REVERSE);

        //limeLight = robot.hardwareMap.get(Limelight3A.class, "LimeLight");
    }


    public void shoot(double power) {
        flywheelL.setPower(power);
        flywheelR.setPower(power);
    }

    public void runTransfer(double power2) {
        transfer1.setPower(-power2);
        transfer2.setPower(power2);
    }

    public void on() {
        shooting = true;
    }

    public void off() {
        shooting = false;
    }

    public void positiveHighPow() {
        shootPow += .1;
    }
    public void positiveLowPow() {
        shootPow += .01;
    }

    public void negativeHighPow() {
        shootPow -= .1;
    }
    public void negativeLowPow() {
        shootPow -= .01;
    }

    public Command periodic() {
        return infinite(() -> {
            if(shooting) {
                shoot(-0.000844281 * Math.pow(goalDist(), 2) + 0.0931849 * goalDist() - 1.5631);
                runTransfer(1);
            } else {
                shoot(0);
                runTransfer(0);
            }
        });
    }
}



