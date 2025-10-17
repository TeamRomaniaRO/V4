package org.firstinspires.ftc.teamcode.Commands.ArmsCommands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Subsystems.Arms;

public class ArmsClose extends CommandBase {
    private final Arms arms;

    public ArmsClose(Arms arms) {
        this.arms = arms;
        addRequirements(arms);
    }
    @Override
    public void initialize() {
        arms.armsClosed();
    }

    @Override
    public boolean isFinished() {
        return Math.abs(arms.getPos() - arms.getTargetPos()) < 0.01;
    }
}
