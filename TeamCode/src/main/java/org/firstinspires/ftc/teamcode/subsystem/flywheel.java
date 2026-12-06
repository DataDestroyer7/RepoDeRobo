package org.firstinspires.ftc.teamcode.subsystem;

import static com.pedropathing.ivy.commands.Commands.*;


import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class flywheel {
    private HardwareMap hardwareMap;
    private final DcMotor flywheelMotor1;
    private final DcMotor flywheelMotor2;
    private Mode mode = Mode.OFF;
    public flywheel(HardwareMap hardwareMap) {
        this.flywheelMotor1 = hardwareMap.get(DcMotor.class, "flywheelMotor1");
        this.flywheelMotor2 = hardwareMap.get(DcMotor.class, "flywheelMotor2");
    }

    public Command on() {
        return instant(() -> mode = Mode.ON);
    }

    public Command off() {
        return instant(() -> mode = Mode.OFF);
    }

    public Command reverse() {
        return instant(() -> mode = Mode.REVERSE);
    }
    public Command toggle() {
        return conditional(() -> mode == Mode.OFF, on(), off());
    }
    public Command periodic() {
        return infinite(() -> {
                    switch (mode) {
                        case ON:
                            // setPower(condition ? valueIfTrue : valueIfFalse)
                            flywheelMotor1.setPower(0.7);
                            flywheelMotor2.setPower(0.7);
                            break;
                        case OFF:
                            flywheelMotor1.setPower(0);
                            flywheelMotor2.setPower(0);
                            break;
                        case REVERSE:
                            flywheelMotor1.setPower(-0.7);
                            flywheelMotor2.setPower(-0.7);
                            break;
                    }
                }
        );
    }

    enum Mode {
        ON,
        OFF,
        REVERSE}
}
