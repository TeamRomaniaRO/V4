package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

public class Lift extends SubsystemBase {
    private MotorEx lift;
    double power = 0;
    public Lift(HardwareMap hardwareMap){
        lift = new MotorEx(hardwareMap, "lift");
        lift.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        lift.setRunMode(Motor.RunMode.RawPower);
    }

    @Override
    public void periodic() {
        lift.set(power);
    }

    public void setPower(double power){
        this.power = power;
    }
}
