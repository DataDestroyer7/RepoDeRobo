package org.firstinspires.ftc.teamcode.teleop;

import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystem.flywheel;
import org.firstinspires.ftc.teamcode.subsystem.intake;

@TeleOp(name = "Pedro Teleop")
public class teleop2 extends OpMode {

    private Follower follower;

    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
    }

    @Override
    public void loop() {
        follower.manual(
                -gamepad1.left_stick_y,
                gamepad1.left_stick_x,
                gamepad1.right_stick_x
        );
        if (gamepad1.crossWasPressed()) {
            Command toggle = intake.toggle();

        }
        if (gamepad1.bWasPressed()) {
            Command reverse = intake.reverse();
        }
        if (gamepad1.bWasReleased()) {
            Command off = intake.off();
        }
        if (gamepad1.rightTriggerWasPressed()) {
            Command flywheelon = flywheel.on();
        }
        if (gamepad1.leftTriggerWasPressed()) {
            Command flywheeloff = flywheel.off();
        }


        follower.update();
    }
}
