package org.firstinspires.ftc.teamcode.Commands.IndexerCommands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Subsystems.Indexer;

public class IndexerRunReversedLow extends CommandBase {
    private final Indexer indexer;

    public IndexerRunReversedLow(Indexer indexer) {
        this.indexer = indexer;
        addRequirements(indexer);
    }

    @Override
    public void execute() {
        indexer.runReverseLow();
    }

    @Override
    public boolean isFinished() {
        return false;
    }

    @Override
    public void end(boolean interrupted) {
        indexer.stop();
    }
}

