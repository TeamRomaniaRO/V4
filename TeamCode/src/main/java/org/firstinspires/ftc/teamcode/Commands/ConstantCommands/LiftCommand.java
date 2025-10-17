package org.firstinspires.ftc.teamcode.Commands.ConstantCommands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Subsystems.Lift;

import java.util.function.Supplier;

public class LiftCommand extends CommandBase {
    private final Lift lift;
    private final Supplier<Double> leftTrigger, rightTrigger;

    public LiftCommand(Lift lift, Supplier<Double> leftTrigger, Supplier<Double> rightTrigger) {
        this.lift = lift;
        this.leftTrigger = leftTrigger;
        this.rightTrigger = rightTrigger;
        addRequirements(lift);
    }
    @Override
    public void execute(){
        double leftPower = leftTrigger.get();
        double rightPower = rightTrigger.get();
        double liftPower = leftPower - rightPower;
        lift.setPower(liftPower);
    }
    @Override
    public boolean isFinished() {
        return false;
    }
}
