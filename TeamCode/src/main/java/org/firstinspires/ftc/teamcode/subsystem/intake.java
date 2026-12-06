package org.firstinspires.ftc.teamcode.subsystem;

import static com.pedropathing.ivy.commands.Commands.*;


import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class intake {
    private HardwareMap hardwareMap;
    private final DcMotor intakeMotor;

    private Mode mode = Mode.OFF;
    public intake(HardwareMap hardwareMap){
        this.intakeMotor = hardwareMap.get(DcMotor.class, "intake");
    }
    //private DcMotor intakeMotor = hardwareMap.get(DcMotor.class, "intake");

    public Command on() {
        return instant(() -> mode = Mode.ON).requiring(intakeMotor);
    }

    public Command off() {
        return instant(() -> mode = Mode.OFF).requiring(intakeMotor);
    }

    public Command reverse() {
        return instant(() -> mode = Mode.REVERSE).requiring(intakeMotor);
    }
    public Command toggle() {
        return conditional(() -> mode == Mode.OFF, on(), off());
    }
    public Command periodic() {
        return infinite(() -> {
                    switch (mode) {
                        case ON:
                            // setPower(condition ? valueIfTrue : valueIfFalse)
                            intakeMotor.setPower(0.7);
                            break;
                        case OFF:
                            intakeMotor.setPower(0);
                            break;
                        case REVERSE:
                            intakeMotor.setPower(-0.7);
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
