package org.firstinspires.ftc.teamcode.subsystems;

import static com.pedropathing.ivy.commands.Commands.infinite;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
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


public class Drivetrain {
    Robot robot;
    public PoseFactory poseFactory = PoseFactory.degrees();

    public boolean red= false;
    public boolean blue = false;

    public DcMotor frontLeftDrive, frontRightDrive, backLeftDrive, backRightDrive;
    public double drivePower;
    public double slow = .75;

    public double goalX;
    public double goalY;
    /*public double redGoalXDiff = 57.75;
    public double redGoalYDiff = 70.75;
    public double blueGoalXDiff = 84.75;
    public double blueGoalYDiff = 70.75;*/

    public double aimHeading() {
        return Math.atan2(
                goalY - robot.follower.pose().y(),
                goalX - robot.follower.pose().x()
        );
    }

    public Pose redResetPose = poseFactory.of(55.75, 7.75, 90);
    public Pose blueResetPose = poseFactory.of(37.75, 43.75, 270);

    //Field Centric
    public GoBildaPinpointDriver pinpointOdometry;

    public boolean aiming = false;
    public boolean slowMo = false;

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

    public DrivePowers fieldCentric = ManualDrive.fieldCentric(
            -gamepad1.left_stick_y * drivePower,
            -gamepad1.left_stick_x * drivePower,
            -gamepad1.right_stick_x * drivePower,
            robot.follower.pose().heading()
    );

    public DrivePowers aim = ManualDrive.headingLock(
            robot.follower, Constants.foresightConfig.headingFeedback.get(),
            ManualDrive.fieldCentric(
                    -gamepad1.left_stick_y * .5,
                    -gamepad1.left_stick_x * .5,
                    -gamepad1.right_stick_x * .5,
                    robot.follower.pose().heading()
            ),
            aimHeading(),
            Constants.foresightConfig.headingBrakeCoefficients.get().x(),
            Constants.foresightConfig.headingBrakeCoefficients.get().y(),
            .65
    );

    public void targeting() {
        aiming = true;
    }
    public void driving() {
        aiming = false;
    }

    public void slow() {
        slowMo = true;
    }

    public void fast() {
        slowMo = false;
    }

    public void redInit() {
        red = true;
    }
    public void blueInit() {
        blue = true;
    }

    public void rightSide() {
        if(red) {
            goalX = 57.75;
            goalY = 52.75;
        }
        if(blue) {
            goalX = 84.75;
            goalY = 88.75;
        }
    }

    public void leftSide() {
        if(red) {
            goalX = 57.75;
            goalY = 88.75;
        }
        if(blue) {
            goalX = 84.75;
            goalY = 52.75;
        }
    }

    public Command periodic() {
        return infinite(() -> {
            if(aiming) {
                robot.follower.manual(aim);
            } else {
                robot.follower.manual(fieldCentric);
            }

            if(slowMo) {
                drivePower = .75;
            } else {
                    drivePower = 1;
            }

            if(robot.follower.pose().x() <= 72.5) {
                rightSide();
            }
            if(robot.follower.pose().x() > 72.5) {
                leftSide();
            }
        });
    }
}
