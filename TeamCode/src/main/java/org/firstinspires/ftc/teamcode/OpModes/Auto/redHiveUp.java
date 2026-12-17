package org.firstinspires.ftc.teamcode.OpModes.Auto;

import static com.pedropathing.api.Paths.curve;
import static com.pedropathing.api.Paths.line;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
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

@Autonomous(name="Red Hive Up")
public class redHiveUp extends RobotOpMode {
    Robot robot;
    public PoseFactory poseFactory = PoseFactory.degrees();
    Pose startPose = poseFactory.of(55.75, 7.75, 90);
    Pose flower = poseFactory.of(15.75, 46.75, 90);
    Pose park = poseFactory.of(15.75, 92.75, 90);

    public Path intake() {
        return line(startPose, flower).linear(startPose, flower);
    }

    public Path park() {
        return line(flower, park).linear(flower, park);
    }

    public Command shoot() {
        return instant(() ->
                robot.launcher.on()
        );
    }

    public Command stopShoot() {
        return instant(() ->
                robot.launcher.off()
        );
    }

    public Command auto() {
        return sequential(
                shoot(),
                waitMs(10000),
                stopShoot(),
                follow(robot.follower, intake()),
                follow(robot.follower, park())
        );
    }

    @Override
    public void init() {
        robot = new Robot(this);
        robot.follower.setPose(startPose);
        Scheduler.reset();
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
