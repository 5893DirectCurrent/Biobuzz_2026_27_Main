package org.firstinspires.ftc.teamcode.OpModes.Auto;

import static com.pedropathing.api.Paths.curve;
import static com.pedropathing.api.Paths.line;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import org.firstinspires.ftc.teamcode.Robot.Robot;
import org.firstinspires.ftc.teamcode.Robot.RobotOpMode;

@Autonomous(name="Red Hive Down")
public class redHiveDown extends RobotOpMode {
    protected Robot robot;
    public PoseFactory poseFactory = PoseFactory.degrees();
    Pose startPose = poseFactory.of(13.75, 133.75, 270);
    Pose park = poseFactory.of(13.75, 121.75, 270);

    public Path park() {
        return line(startPose, park).linear(startPose, park);
    }

    public Command auto() {
        return sequential(
                follow(robot.follower, park())
        );
    }

    @Override
    public void init() {
        robot = new Robot(this);
        Scheduler.reset();
        robot.follower.setPose(startPose);
        robot.drivetrain.redInit();

        schedule(
                robot.drivetrain.periodic(),
                robot.launcher.periodic(),
                robot.intake.periodic()
        );

        robot.drivetrain.pinpointOdometry.update();
        robot.follower.update();
    }

    @Override
    public void start() {
        schedule(auto());
    }

    @Override
    public void loop() {
        robot.follower.update();
        Scheduler.execute();

        robot.drivetrain.pinpointOdometry.update();
    }

    @Override
    public void stop() {
        autoEnd = robot.follower.pose();
    }
}
