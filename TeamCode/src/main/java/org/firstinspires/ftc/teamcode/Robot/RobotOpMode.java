package org.firstinspires.ftc.teamcode.Robot;

import static com.pedropathing.ivy.Scheduler.schedule;

import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;

public abstract class RobotOpMode extends OpMode {
    protected Robot robot;
    //public Pose2D startPos = new Pose2D(DistanceUnit.INCH, 61.75, 133.75, AngleUnit.RADIANS, 4.7124);

    @Override
    public void init() {
        Scheduler.reset();

        robot = new Robot(this);
        schedule(
                robot.launcher.periodic()
                //robot.intake.periodic(),
                //robot.shootPoseRed.periodic(),
                //robot.shootPoseBlue.periodic()
                //robot.redAutoTurn.periodic()
        );
    }

    /*@Override
    public void start() {
        robot.drivetrain.pinpointOdometry.setPosition(startPos);
        robot.drivetrain.pinpointOdometry.update();
    }*/

    @Override
    public void init_loop() {
        Scheduler.execute();
        robot.drivetrain.pinpointOdometry.update();
    }

    @Override
    public void loop() {
        Scheduler.execute();

        if(!robot.drivetrain.RobotCentric) {
            telemetry.addData("Drive:", "Field Centric");
            telemetry.addData("Front Left:", robot.drivetrain.frontLeftSpeedF);
            telemetry.addData("Front Right:", robot.drivetrain.frontRightSpeedF);
            telemetry.addData("Back Left:", robot.drivetrain.backLeftSpeedF);
            telemetry.addData("Back Right:", robot.drivetrain.backRightSpeedF);
        } else {
            telemetry.addData("Drive:", "Robot Centric");
            telemetry.addData("Front Left:", robot.drivetrain.frontLeftSpeedR);
            telemetry.addData("Front Right:", robot.drivetrain.frontRightSpeedR);
            telemetry.addData("Back Left:", robot.drivetrain.backLeftSpeedR);
            telemetry.addData("Back Right:", robot.drivetrain.backRightSpeedR);
        }
        telemetry.addData("X cord", robot.drivetrain.pinpointOdometry.getPosX(DistanceUnit.INCH));
        telemetry.addData("Y cord", robot.drivetrain.pinpointOdometry.getPosY(DistanceUnit.INCH));
        telemetry.addData("Heading", robot.drivetrain.pinpointOdometry.getHeading(AngleUnit.DEGREES));
        robot.drivetrain.pinpointOdometry.update();
        telemetry.update();
    }
}
