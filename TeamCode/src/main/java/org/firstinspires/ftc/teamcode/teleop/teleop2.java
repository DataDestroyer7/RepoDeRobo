package org.firstinspires.ftc.teamcode.teleop;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystem.flywheel;
import org.firstinspires.ftc.teamcode.subsystem.intake;

@TeleOp(name = "Master (Pedro) Teleop")
public class teleop2 extends OpMode {

    private Follower follower;
    private final PoseFactory p = PoseFactory.degrees();
    private final Pose startPose = p.of(9.2, 114, 180);
    private intake intakeSys; //uses "intake" DcMotors
    private flywheel flywheelSys; //uses "flywheelMotor1" & "flywheelMotor2" DcMotors

    private Gamepad prevGamepad = new Gamepad();

    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        follower.setPose(startPose);
        intakeSys = new intake(hardwareMap);
        flywheelSys = new flywheel(hardwareMap);
    }

    @Override
    public void loop() {
        DrivePowers powers = ManualDrive.fieldCentric(
                -gamepad1.left_stick_y,
                -gamepad1.left_stick_x,
                -gamepad1.right_stick_x,
                follower.pose().heading()
        );
        if (gamepad1.right_trigger > 0.5) {
            intakeSys.on();
        }
        if (gamepad1.left_trigger > 0.5) {
            intakeSys.reverse();
        }
        if (gamepad1.right_trigger == 0 && gamepad1.left_trigger == 0) {
            intakeSys.off();
        }
        if (gamepad1.a) {
            flywheelSys.on();
        }
        if (gamepad1.b) {
            flywheelSys.off();
        }

        if(gamepad1.dpad_up && !prevGamepad.dpad_up){
            flywheelSys.speedStandard();
        }
        if(gamepad1.dpad_right && !prevGamepad.dpad_right){
            flywheelSys.speedUp();
        }
        if(gamepad1.dpad_left && !prevGamepad.dpad_left){
            flywheelSys.speedDown();
        }

        ManualDrive.driveOrHold(follower, powers);
        follower.update();

        prevGamepad.copy(gamepad1);
    }
}
