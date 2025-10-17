package org.firstinspires.ftc.teamcode.Commands.GateCommands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Subsystems.Gate;

public class GateOpenCommand extends CommandBase {
    private final Gate gate;

    public GateOpenCommand(Gate gate) {
        this.gate = gate;
        addRequirements(gate);

    }

    @Override
    public void initialize() {
        gate.setPos(0.1);
    }

    @Override
    public boolean isFinished() {
        return true;
    }
}
