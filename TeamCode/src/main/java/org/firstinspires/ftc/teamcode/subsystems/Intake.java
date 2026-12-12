package org.firstinspires.ftc.teamcode.subsystems;

import static com.pedropathing.ivy.commands.Commands.infinite;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.firstinspires.ftc.teamcode.Robot.Robot;

public class Intake {
    Robot robot;
    public CRServo intake = null;
    public boolean activated;
    public boolean outtake = false;

    public Intake(Robot robot) {
        intake = robot.hardwareMap.get(CRServo.class, "IntakeServo");
    }

    public void setPower(double power) {
        intake.setPower(power);
    }

    public void on() {
        activated = true;
    }

    public void off() {
        activated = false;
    }

    public void out() {
        outtake = true;
    }
    public void in() {
        outtake = false;
    }

    public Command periodic() {
        return infinite(() -> {
            if(activated) {
                setPower(1);
            } else {
                setPower(0);
            }

            if(outtake) {
                intake.setDirection(CRServo.Direction.FORWARD);
                robot.launcher.runTransfer(-1);
            } else {
                intake.setDirection(DcMotor.Direction.REVERSE);
            }
        });
    }
}
