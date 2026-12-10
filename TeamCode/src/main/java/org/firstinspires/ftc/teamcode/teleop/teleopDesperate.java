package org.firstinspires.ftc.teamcode.teleop;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.teamcode.subsystem.flywheel;
import org.firstinspires.ftc.teamcode.subsystem.intake;

@TeleOp(name="Backup TeleOp")
public class teleopDesperate extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        // Declare our motors
        // Make sure your ID's match your configuration
        DcMotor frontLeftMotor = hardwareMap.dcMotor.get("frontLeftMotor");
        DcMotor backLeftMotor = hardwareMap.dcMotor.get("backLeftMotor");
        DcMotor frontRightMotor = hardwareMap.dcMotor.get("frontRightMotor");
        DcMotor backRightMotor = hardwareMap.dcMotor.get("backRightMotor");

        DcMotor flywheel1 = hardwareMap.dcMotor.get("flywheelMotor1");
        DcMotor flywheel2 = hardwareMap.dcMotor.get("flywheelMotor2");
        DcMotor intake = hardwareMap.dcMotor.get("intake");

        intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        double intakePower = 0.7;
        double flywheelPower = 0.7;

        Gamepad previousGamepad = new Gamepad();

        // Reverse the right side motors. This may be wrong for your setup.
        // If your robot moves backwards when commanded to go forwards,
        // reverse the left side instead.
        // See the note about this earlier on this page.
        frontLeftMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        backLeftMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        waitForStart();

        if (isStopRequested()) return;

        while (opModeIsActive()) {
            double y = -gamepad1.left_stick_y; // Remember, Y stick value is reversed
            double x = gamepad1.left_stick_x * 1.1; // Counteract imperfect strafing
            double rx = gamepad1.right_stick_x;

            // Denominator is the largest motor power (absolute value) or 1
            // This ensures all the powers maintain the same ratio,
            // but only if at least one is out of the range [-1, 1]
            double denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1);
            double frontLeftPower = ((y + x + rx) / denominator) * 0.8;
            double backLeftPower = ((y - x + rx) / denominator) * 0.8;
            double frontRightPower = ((y - x - rx) / denominator) * 0.8;
            double backRightPower = ((y + x - rx) / denominator) * 0.8;

            frontLeftMotor.setPower(frontLeftPower);
            backLeftMotor.setPower(backLeftPower);
            frontRightMotor.setPower(frontRightPower);
            backRightMotor.setPower(backRightPower);

            if (gamepad1.right_trigger > 0.5) intake.setPower(-intakePower);
            if (gamepad1.left_trigger < 0.5) intake.setPower(intakePower);
            if (gamepad1.right_trigger == 0 && gamepad1.left_trigger == 0) intake.setPower(0);

            if (gamepad1.a) {
                flywheel1.setPower(flywheelPower);
                flywheel2.setPower(flywheelPower);
            }
            if (gamepad1.b) {
                flywheel1.setPower(0);
                flywheel2.setPower(0);
            }
            if(!gamepad1.dpad_right && previousGamepad.dpad_right){
                flywheelPower += 0.1;
                flywheel1.setPower(flywheelPower);
                flywheel2.setPower(flywheelPower);
            }
            if(!gamepad1.dpad_left && previousGamepad.dpad_left){
                flywheelPower -= 0.1;
                flywheel1.setPower(flywheelPower);
                flywheel2.setPower(flywheelPower);
            }
            if(!gamepad1.dpad_up && previousGamepad.dpad_up){
                flywheelPower = 0.7;
                flywheel1.setPower(flywheelPower);
                flywheel2.setPower(flywheelPower);
            }
            previousGamepad.copy(gamepad1);
        }
    }
}
