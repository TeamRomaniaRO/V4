package org.firstinspires.ftc.teamcode.Commands.IndexerCommands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Subsystems.Indexer;


public class IndexerRunLow extends CommandBase {
    private final Indexer indexer;
    public IndexerRunLow(Indexer indexer) {
        this.indexer = indexer;

        addRequirements(indexer);
    }

    @Override
    public void execute() {
        indexer.runLow();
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
