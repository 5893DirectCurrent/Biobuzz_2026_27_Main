package org.firstinspires.ftc.teamcode.subsystems;

import static com.pedropathing.ivy.commands.Commands.infinite;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.Robot.Robot;

public class RedAutoTurn {
    Robot robot;
    public double heading;
    public double aimHeading;
    public double goalXDiff = 58.75;
    public double goalYDiff = 70.75;
    public boolean facingGoal = false;

    public RedAutoTurn(Robot robot) {
        goalXDiff = 58.75 - robot.drivetrain.pinpointOdometry.getPosX(DistanceUnit.INCH);
        goalYDiff = 70.75 - robot.drivetrain.pinpointOdometry.getPosY(DistanceUnit.INCH);

        aimHeading = Math.atan2(goalYDiff, goalXDiff);

        heading = robot.drivetrain.pinpointOdometry.getHeading(AngleUnit.RADIANS);
    }

    public void tracking() {
        facingGoal = true;
    }

    public void notTracking() {
        facingGoal = false;

    }
}
