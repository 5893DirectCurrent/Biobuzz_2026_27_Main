package org.firstinspires.ftc.teamcode.subsystems;

import static com.pedropathing.ivy.commands.Commands.infinite;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;
import com.pedropathing.revhub.localizers.RevHubIMU;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.hardware.kauailabs.NavxMicroNavigationSensor;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.AxesOrder;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.Robot.Robot;
import org.firstinspires.ftc.teamcode.pedro.Constants;
//import org.firstinspires.ftc.teamcode.pedro.Constants;

public class Drivetrain {
    Robot robot;
    public PoseFactory poseFactory = PoseFactory.degrees();

    public DcMotor frontLeftDrive, frontRightDrive, backLeftDrive, backRightDrive;
    public double frontLeftSpeedR, frontRightSpeedR, backLeftSpeedR, backRightSpeedR;
    public double frontLeftSpeedF, frontRightSpeedF, backLeftSpeedF, backRightSpeedF;
    public double drivePower = 1;
    public double max;
    public double slow = .75;
    public double aimHeading;
    public double redGoalXDiff = 57.75;
    public double redGoalYDiff = 70.75;
    public double blueGoalXDiff = 84.75;
    public double blueGoalYDiff = 70.75;

    public Pose redResetPose = poseFactory.of(55.75, 7.75, 90);
    public Pose blueResetPose = poseFactory.of(37.75, 43.75, 270);

    //Field Centric
    public GoBildaPinpointDriver pinpointOdometry;

    //Hardware mapping
    public Drivetrain(Robot robot) {
        //Map drive motors
        frontLeftDrive = robot.hardwareMap.get(DcMotor.class, "frontLeftMotor");
        frontRightDrive = robot.hardwareMap.get(DcMotor.class, "frontRightMotor");
        backLeftDrive = robot.hardwareMap.get(DcMotor.class, "backLeftMotor");
        backRightDrive = robot.hardwareMap.get(DcMotor.class, "backRightMotor");

        frontLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        frontRightDrive.setDirection(DcMotor.Direction.FORWARD);
        backLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        backRightDrive.setDirection(DcMotor.Direction.FORWARD);

        frontLeftDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontRightDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backLeftDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backRightDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        pinpointOdometry = robot.hardwareMap.get(GoBildaPinpointDriver.class, "Pinpoint");

    }
    public Command periodic() {
        return infinite(() -> {
        });
    }
}
