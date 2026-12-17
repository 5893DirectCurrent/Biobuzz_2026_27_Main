package org.firstinspires.ftc.teamcode.OpModes.TeleOp;

import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.ManualDrive;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.Robot.RobotOpMode;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@TeleOp(name="Red TeleOp", group="Linear OpMode")
public class TeleOpRed extends RobotOpMode {
    @Override
    public void init() {
        robot.drivetrain.redInit();
        super.init();
    }

    @Override
    public void loop() {
        super.loop();
        //Gamepad1/Driver

        if (gamepad1.left_bumper) {
            robot.drivetrain.drivePower = robot.drivetrain.slow;
        } else {
            robot.drivetrain.drivePower = 1;
        }

        if (gamepad1.right_trigger > 0.5 || gamepad2.a) {
            robot.intake.on();
        } else {
            robot.intake.off();
        }

        if (gamepad1.left_trigger > 0.5) {
            robot.intake.out();
            robot.intake.on();
        } else {
            robot.intake.in();
        }

        //Pinpoint
        if(gamepad1.y) {
            robot.drivetrain.pinpointOdometry.setHeading(90, AngleUnit.DEGREES);
        }

        if(gamepad1.a) {
            robot.drivetrain.targeting();
        } else {
            robot.drivetrain.driving();
        }

        if(gamepad1.share) {
            robot.follower.setPose(robot.drivetrain.redResetPose);
        }

        if(gamepad1.left_bumper) {
            robot.drivetrain.slow();
        } else {
            robot.drivetrain.fast();
        }

        //Gamepad2/Operator
        if(gamepad2.a) {
            robot.launcher.on();
            robot.intake.on();
        } else {
            robot.launcher.off();
        }

        if(gamepad2.leftBumperWasReleased() & robot.launcher.shootPow < 1) {
            robot.launcher.negativeLowPow();
        }

        if(gamepad2.rightBumperWasReleased() & robot.launcher.shootPow > 0) {
            robot.launcher.positiveLowPow();
        }

        if(gamepad2.leftTriggerWasReleased() & robot.launcher.shootPow < 1) {
            robot.launcher.negativeHighPow();
        }

        if(gamepad2.rightTriggerWasReleased() & robot.launcher.shootPow > 0) {
            robot.launcher.positiveHighPow();
        }

        telemetry.addData("Forward", robot.drivetrain.fieldCentric.forward());
        telemetry.addData("Strafe", robot.drivetrain.fieldCentric.strafe());
        telemetry.addData("Turn", robot.drivetrain.fieldCentric.turn());

        telemetry.addData("X cord", robot.drivetrain.pinpointOdometry.getPosX(DistanceUnit.INCH));
        telemetry.addData("Y cord", robot.drivetrain.pinpointOdometry.getPosY(DistanceUnit.INCH));
        telemetry.addData("Heading", robot.drivetrain.pinpointOdometry.getHeading(AngleUnit.DEGREES));
        telemetry.addData("Aim Heading", Math.toDegrees(robot.drivetrain.aimHeading()));

        telemetry.addData("Shoot Power", -0.000844281 * Math.pow(robot.launcher.goalDist(), 2) + 0.0931849 * robot.launcher.goalDist() - 1.5631);

        telemetry.update();
        robot.drivetrain.pinpointOdometry.update();
        robot.follower.update();
    }
}