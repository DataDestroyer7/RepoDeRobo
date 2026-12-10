package org.firstinspires.ftc.teamcode.subsystem;

import static com.pedropathing.ivy.commands.Commands.*;


import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class flywheel {
    private HardwareMap hardwareMap;
    private final DcMotor flywheelMotor1;
    private final DcMotor flywheelMotor2;
    private Mode mode = Mode.OFF;
    private double wheelSpeed = 0.7;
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

    public Command speedUp(){
        if(wheelSpeed < 1) {
            return instant(() -> wheelSpeed += 0.1);
        }
        else{
            return instant(() -> wheelSpeed = 1);
        }
    }

    public Command speedDown(){
        if(wheelSpeed > 0){
            return instant(() -> wheelSpeed -= 0.1);
        }
        else{
            return instant(() -> wheelSpeed = 0);
        }
    }

    public Command speedStandard(){ return instant(() -> wheelSpeed = 0.7); }

    public Command periodic() {
        return infinite(() -> {
                    switch (mode) {
                        case ON:
                            // setPower(condition ? valueIfTrue : valueIfFalse)
                            flywheelMotor1.setPower(-wheelSpeed);
                            flywheelMotor2.setPower(-wheelSpeed);
                            break;
                        case OFF:
                            flywheelMotor1.setPower(0);
                            flywheelMotor2.setPower(0);
                            break;
                        case REVERSE:
                            flywheelMotor1.setPower(wheelSpeed);
                            flywheelMotor2.setPower(wheelSpeed);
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
