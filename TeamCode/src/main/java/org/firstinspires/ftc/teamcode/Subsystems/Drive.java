package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

public class Drive extends SubsystemBase {
    private MotorEx left, right;
    private double leftPower = 0, rightPower = 0;
    public Drive(HardwareMap hardwareMap){
        left = new MotorEx(hardwareMap, "left");
        right = new MotorEx(hardwareMap, "right");
        left.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        right.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        left.setInverted(true);
    }
    @Override
    public void periodic(){
        left.set(leftPower);
        right.set(rightPower);
    }
    public void setPowers(double leftPower, double rightPower){
        this.leftPower = leftPower;
        this.rightPower = rightPower;
    }
    public double getLeftPower() { return leftPower; }
    public double getRightPower() { return rightPower; }
}
