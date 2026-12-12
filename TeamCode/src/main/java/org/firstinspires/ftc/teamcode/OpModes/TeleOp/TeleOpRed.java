package org.firstinspires.ftc.teamcode.OpModes.TeleOp;

import com.pedropathing.controllers.Controller;
import com.pedropathing.controllers.PIDController;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.ManualDrive;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.Robot.RobotOpMode;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@TeleOp(name="redSide", group="Linear OpMode")
public class TeleOpRed extends RobotOpMode {
    @Override
    public void init() {
        super.init();
    }

    @Override
    public void loop() {
        super.loop();

        robot.drivetrain.aimHeading = Math.atan2(
                robot.drivetrain.redGoalYDiff - robot.follower.pose().y(),
                robot.drivetrain.redGoalXDiff - robot.follower.pose().x()
        );

        DrivePowers fieldCentric = ManualDrive.fieldCentric(
                -gamepad1.left_stick_y * robot.drivetrain.drivePower,
                -gamepad1.left_stick_x * robot.drivetrain.drivePower,
                -gamepad1.right_stick_x * robot.drivetrain.drivePower,
                 robot.follower.pose().heading()
        );

        DrivePowers aim = ManualDrive.headingLock(
                robot.follower, Constants.foresightConfig.headingFeedback.get(),
                ManualDrive.fieldCentric(
                        -gamepad1.left_stick_y * .5,
                        -gamepad1.left_stick_x * .5,
                        -gamepad1.right_stick_x * .5,
                        robot.follower.pose().heading()
                ),
                robot.drivetrain.aimHeading,
                Constants.foresightConfig.headingBrakeCoefficients.get().x(),
                Constants.foresightConfig.headingBrakeCoefficients.get().y(),
                .65
        );

        //Gamepad1/Driver

        if (gamepad1.left_bumper) {
            robot.drivetrain.drivePower = robot.drivetrain.slow;
        } else {
            robot.drivetrain.drivePower = 1;
        }

        if (gamepad1.right_trigger > 0.5) {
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
            robot.follower.manual(aim);
        } else {
            robot.follower.manual(fieldCentric);
        }

        if(gamepad1.share) {
            robot.follower.setPose(robot.drivetrain.redResetPose);
        }

        //Gamepad2/Operator
        if(gamepad2.a) {
            robot.launcher.on();
        } else {
            robot.launcher.off();
        }

        if(gamepad2.leftBumperWasReleased() & robot.launcher.shootPow < 1) {
            robot.launcher.positivePow();
        }

        if(gamepad2.rightBumperWasReleased() & robot.launcher.shootPow > 0) {
            robot.launcher.negativePow();
        }

        telemetry.addData("Forward", fieldCentric.forward());
        telemetry.addData("Strafe", fieldCentric.strafe());
        telemetry.addData("Turn", fieldCentric.turn());

        telemetry.addData("X cord", robot.drivetrain.pinpointOdometry.getPosX(DistanceUnit.INCH));
        telemetry.addData("Y cord", robot.drivetrain.pinpointOdometry.getPosY(DistanceUnit.INCH));
        telemetry.addData("Heading", robot.drivetrain.pinpointOdometry.getHeading(AngleUnit.DEGREES));
        telemetry.addData("Aim Heading", Math.toDegrees(robot.drivetrain.aimHeading));

        telemetry.addData("Shoot Power", robot.launcher.shootPow);

        telemetry.update();
        robot.drivetrain.pinpointOdometry.update();
        robot.follower.update();
    }
}