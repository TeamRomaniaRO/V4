package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.ServoEx;

public class Gate extends SubsystemBase {
    private ServoEx gateLeft, gateRight;
    private double pos = 0.1;
    public Gate(HardwareMap hardwareMap){
        gateLeft = new ServoEx(hardwareMap, "gateLeft");
        gateRight = new ServoEx(hardwareMap, "gateRight");
        gateLeft.setInverted(true);
    }
    @Override
    public void periodic(){
        gateLeft.set(pos);
        gateRight.set(pos);
    }
    public void setPos(double pos){
        this.pos = pos;
    }
    public double getPos(){
        return pos;
    }
}
