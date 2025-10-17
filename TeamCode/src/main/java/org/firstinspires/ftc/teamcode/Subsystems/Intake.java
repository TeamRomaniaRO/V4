package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

public class Intake extends SubsystemBase {
    private MotorEx intake;
    public Intake(HardwareMap hardwareMap){
        intake = new MotorEx(hardwareMap, "intake");
        intake.setInverted(true);
        intake.setRunMode(Motor.RunMode.RawPower);
        intake.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
    }
    public void setForward(){
        intake.set(1);
    }
    public void stop(){
        intake.set(0);
    }
    public void setReverse(){
        intake.set(-1);
    }
}
