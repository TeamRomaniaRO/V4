package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

public class Indexer extends SubsystemBase {
    private MotorEx indexer;
    double power = 0;
    public Indexer(HardwareMap hardwareMap){
        indexer = new MotorEx(hardwareMap, "indexer");
        indexer.setInverted(true);
        indexer.setRunMode(Motor.RunMode.RawPower);
        indexer.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
    }

    @Override
    public void periodic() {
        indexer.set(power);
    }
    public void setPower(double power){
        this.power = power;
    }

    public void stop(){setPower(0);}
    public void runLow(){
        setPower(0.4);
    }

    public void runHigh(){
        setPower(0.8);
    }

    public void runReverseLow(){
        setPower(-0.4);
    }

    public void runReverseHigh(){
        setPower(-1);
    }
}
