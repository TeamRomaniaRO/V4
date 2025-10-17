package org.firstinspires.ftc.teamcode.Commands.IntakeCommands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Subsystems.Intake;

public class IntakeOnCommand extends CommandBase {
    private final Intake intake;

    public IntakeOnCommand(Intake intake) {
        this.intake = intake;
        addRequirements(intake);
    }
    @Override
    public void execute(){
            intake.setForward();
    }
    @Override
    public boolean isFinished(){
        return false;
    }
    @Override
    public void end(boolean interrupted){
        intake.stop();
    }
}
