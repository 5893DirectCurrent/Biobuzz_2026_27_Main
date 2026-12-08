package org.firstinspires.ftc.teamcode.OpModes.TeleOp;

import com.pedropathing.follower.ManualDrive;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Robot.RobotOpMode;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

@TeleOp(name="redSide", group="Linear OpMode")
public class TeleOpRed extends RobotOpMode {
    @Override
    public void init() {
        super.init();
    }

    @Override
    public void start() {
    }

    @Override
    public void loop() {
        if(robot.drivetrain.RobotCentric)
            robot.drivetrain.robotCentric(
                    -gamepad1.left_stick_y,
                    gamepad1.left_stick_x,
                    gamepad1.right_stick_x
            );

        if(!robot.drivetrain.RobotCentric)
            robot.drivetrain.fieldCentric(
                    -gamepad1.left_stick_y,
                    gamepad1.left_stick_x,
                    gamepad1.right_stick_x
            );

        //Gamepad1/Driver
        /*if(gamepad1.a) {
            robot.redAutoTurn.tracking();
        } else {
            robot.redAutoTurn.notTracking();
        }*/

        //ManualDrive.headingLock();

        if(gamepad1.left_bumper) {
            robot.drivetrain.drivePower = robot.drivetrain.slow;
        } else {
            robot.drivetrain.drivePower = 1;
        }

        /*if(gamepad1.right_trigger > 0.5) {
            robot.intake.on();
        } else {
            robot.intake.off();
        }

        if(gamepad1.left_trigger > 0.5) {
            robot.intake.out();
            robot.intake.on();
        } else {
            robot.intake.off();
            robot.intake.in();
        }*/

        //Pinpoint
        if(gamepad1.y) {
            robot.drivetrain.pinpointOdometry.setHeading(0, AngleUnit.RADIANS);
        }

        //IMU
        /*if(gamepad1.y) {
            robot.drivetrain.imu.resetYaw();
        }*/

        if(gamepad1.share) {
            robot.drivetrain.RobotCentric = true;
        }


        /*if(gamepad1.dpad_left) {
            robot.shootPoseRed.runToLeft();
        } else robot.shootPoseRed.notShootingLeft();
        if(gamepad1.dpad_right) {
            robot.shootPoseRed.runToRight();
        } else {
            robot.shootPoseRed.notShootingRight();
        }*/

        //Gamepad2/Operator
        if(gamepad2.a) {
            robot.launcher.on();
        } else {
            robot.launcher.off();
        }

        super.loop();
    }
}