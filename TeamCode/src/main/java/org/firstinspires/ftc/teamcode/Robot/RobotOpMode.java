package org.firstinspires.ftc.teamcode.Robot;

import static com.pedropathing.ivy.Scheduler.schedule;

import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.pedro.Constants;

public abstract class RobotOpMode extends OpMode {
    protected Robot robot;
    public static Pose autoEnd = new Pose(0, 0, 0);

    @Override
    public void init() {
        Scheduler.reset();

        robot = new Robot(this);

        schedule(
                robot.drivetrain.periodic(),
                robot.launcher.periodic(),
                robot.intake.periodic()
                //robot.shootPoseRed.periodic(),
                //robot.shootPoseBlue.periodic()
                //robot.redAutoTurn.periodic()
        );
        robot.drivetrain.pinpointOdometry.update();
        robot.follower.update();
    }

    @Override
    public void start() {
    }

    @Override
    public void init_loop() {
        Scheduler.execute();
        robot.drivetrain.pinpointOdometry.update();
    }

    @Override
    public void loop() {
        Scheduler.execute();


        robot.drivetrain.pinpointOdometry.update();
        telemetry.update();
        robot.follower.update();
    }

    @Override
    public void stop() {
    }
}
