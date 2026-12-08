package org.firstinspires.ftc.teamcode.OpModes.TeleOp;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

@TeleOp(name="TestTele", group="Linear OpMode")
public class TestTele extends LinearOpMode {

    private ElapsedTime runtime = new ElapsedTime();
    private DcMotor frontLeftDrive = null;
    private DcMotor backLeftDrive = null;
    private DcMotor frontRightDrive = null;
    private DcMotor backRightDrive = null;
    double drivePower = 1;

    public enum DriveState {
        controller,
        goingForward,
        strafingLeft,
        strafingRight,
        goingBack,
        NULL
    }

    public boolean manual = false;

    DriveState driveState = DriveState.NULL;

    double forward;
    double strafe;
    double turn;

    public void controllerDrive() {
        manual = true;
        switch (driveState) {
            case controller:
        }
    }

    public void forwardDrive() {
        manual = false;
        forward = 1;
        strafe = 0;
        turn = 0;
        switch (driveState) {
            case goingForward:
        }
    }

    public void strafeLeft() {
        manual = false;
        forward = 0;
        strafe = -1;
        turn = 0;
        switch (driveState) {
            case strafingLeft:
        }
    }

    public void strafeRight() {
        manual = false;
        forward = 0;
        strafe = 1;
        turn = 0;
        switch (driveState) {
            case strafingRight:
        }
    }

    public void backwardDrive() {
        manual = false;
        forward = -1;
        strafe = 0;
        turn = 0;
        switch (driveState) {
            case goingBack:
        }
    }

    @Override
    public void runOpMode() {

        frontLeftDrive = hardwareMap.get(DcMotor.class, "frontLeftMotor");
        backLeftDrive = hardwareMap.get(DcMotor.class, "backLeftMotor");
        frontRightDrive = hardwareMap.get(DcMotor.class, "frontRightMotor");
        backRightDrive = hardwareMap.get(DcMotor.class, "backRightMotor");

        frontLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        backLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        frontRightDrive.setDirection(DcMotor.Direction.FORWARD);
        backRightDrive.setDirection(DcMotor.Direction.FORWARD);

        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();
        runtime.reset();

        while (opModeIsActive()) {

            if(gamepad1.share) {
                controllerDrive();
            }

            if(gamepad1.dpad_up) {
                forwardDrive();
            }

            if(gamepad1.dpad_left) {
                strafeLeft();
            }

            if(gamepad1.dpad_right) {
                strafeRight();
            }

            if(gamepad1.dpad_down) {
                backwardDrive();
            }

            if(gamepad1.rightBumperWasReleased() & drivePower < 1) {
                drivePower = drivePower + .1;
            }

            if(gamepad1.leftBumperWasReleased() & drivePower > .1) {
                drivePower = drivePower - .1;
            }

            if(manual) {
                forward = -gamepad1.left_stick_y;
                strafe =  gamepad1.left_stick_x;
                turn =  gamepad1.right_stick_x;
            }

            double frontLeftPower  = forward + strafe + turn;
            double frontRightPower  = forward - strafe - turn;
            double backLeftPower = forward - strafe + turn;
            double backRightPower = forward + strafe - turn;

            double frontLeftPower2 = frontLeftPower * drivePower;
            double frontRightPower2 = frontRightPower * drivePower;
            double backLeftPower2 = backLeftPower * drivePower;
            double backRightPower2 = backRightPower * drivePower;

            if(frontLeftPower2 < drivePower & frontLeftPower > 0) {
                frontLeftPower2 = drivePower;
            }

            if(frontRightPower2 < drivePower & frontRightPower > 0) {
                frontRightPower = drivePower;
            }

            if(backLeftPower2 < drivePower & backLeftPower > 0) {
                backLeftPower2 = drivePower;
            }

            if(backRightPower2 < drivePower & backRightPower > 0) {
                backRightPower2 = drivePower;
            }

            if(frontLeftPower2 < 0 & frontLeftPower > -drivePower) {
                frontLeftPower2 = -drivePower;
            }

            if(frontRightPower2 < 0 & frontRightPower > -drivePower) {
                frontRightPower2 = -drivePower;
            }

            if(backLeftPower2 < 0 & backLeftPower > -drivePower) {
                backLeftPower2 = -drivePower;
            }

            if(backRightPower2 < 0 & backRightPower > -drivePower) {
                backRightPower2 = -drivePower;
            }

            frontLeftDrive.setPower(frontLeftPower2);
            frontRightDrive.setPower(frontRightPower2);
            backLeftDrive.setPower(backLeftPower2);
            backRightDrive.setPower(backRightPower2);

            telemetry.addData("Status", "Run Time: " + runtime.toString());

            telemetry.addData("Drive Power:", drivePower);
            telemetry.addData("Forward", forward);
            telemetry.addData("Strafe", strafe);
            telemetry.addData("Turn", turn);
            telemetry.addData("Front left/Right", "%4.2f, %4.2f", frontLeftPower2, frontRightPower2);
            telemetry.addData("Back  left/Right", "%4.2f, %4.2f", backLeftPower2, backRightPower2);
            telemetry.addData("Front left/Right Actual Power", "%4.2f, %4.2f",
                    frontLeftDrive.getPower(), frontRightDrive.getPower());
            telemetry.addData("Front left/Right Actual Power", "%4.2f, %4.2f",
                    backLeftDrive.getPower(), backRightDrive.getPower());

            //telemetry.addData("Drive State:", driveState);

            telemetry.update();
        }
    }}
