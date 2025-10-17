package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.ServoEx;

public class Arms extends SubsystemBase {
    private final ServoEx armLeft, armRight;
    private double targetPos; // track target
    private static final double CLOSED_POS = 0.9;
    private static final double SLIGHTLY_OPEN_POS = 0.26;
    private static final double FULLY_OPEN_POS = 0.12;
    private static final double LEFT_OFFSET = 0.03;

    public Arms(HardwareMap hardwareMap) {
        armLeft = new ServoEx(hardwareMap, "armLeft");
        armRight = new ServoEx(hardwareMap, "armRight");
        armLeft.setInverted(true);
        armsClosed(); // initialize in closed position
    }

    public void armsGuideBarrier() {
        targetPos = SLIGHTLY_OPEN_POS;
        armLeft.set(targetPos - LEFT_OFFSET);
        armRight.set(targetPos);
    }

    public void armsPushBarrier() {
        targetPos = FULLY_OPEN_POS;
        armLeft.set(targetPos - LEFT_OFFSET);
        armRight.set(targetPos);
    }

    public void armsClosed() {
        targetPos = CLOSED_POS;
        armLeft.set(targetPos);
        armRight.set(targetPos);
    }

    public double getPos() {
        return armLeft.getRawPosition();
    }

    public double getTargetPos() {
        return targetPos;
    }
}
