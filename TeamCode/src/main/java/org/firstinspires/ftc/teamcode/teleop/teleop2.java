package org.firstinspires.ftc.teamcode.teleop;

import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystem.flywheel;
import org.firstinspires.ftc.teamcode.subsystem.intake;

@TeleOp(name = "Master (Pedro) Teleop")
public class teleop2 extends OpMode {

    private Follower follower;
    private intake intakeSys; //uses "intake" DcMotors
    private flywheel flywheelSys; //uses "flywheelMotor1" & "flywheelMotor2" DcMotors

    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        intakeSys = new intake(hardwareMap);
        flywheelSys = new flywheel(hardwareMap);
    }

    @Override
    public void loop() {
        follower.manual(
                -gamepad1.left_stick_y,
                gamepad1.left_stick_x,
                gamepad1.right_stick_x
        );
        if (gamepad1.crossWasPressed()) {
            Command toggle = intakeSys.toggle();
        }
        if (gamepad1.bWasPressed()) {
            Command reverse = intakeSys.reverse();
        }
        if (gamepad1.bWasReleased()) {
            Command off = intakeSys.off();
        }
        if (gamepad1.rightTriggerWasPressed()) {
            Command flywheelon = flywheelSys.on();
        }
        if (gamepad1.leftTriggerWasPressed()) {
            Command flywheeloff = flywheelSys.off();
        }


        follower.update();
    }
}
