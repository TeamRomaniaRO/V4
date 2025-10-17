package org.firstinspires.ftc.teamcode.Commands.ConstantCommands;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Subsystems.Drive;

import java.util.function.Supplier;

public class DriveCommand extends CommandBase {
    private final Drive drive;
    private final Supplier<Double> forwardInput;
    private final Supplier<Double> turnInput;

    public DriveCommand(Drive drive, Supplier<Double> forwardInput, Supplier<Double> turnInput) {
        this.drive = drive;
        this.forwardInput = forwardInput;
        this.turnInput = turnInput;
        addRequirements(drive);
    }
    @Override
    public void execute(){
        double forward = forwardInput.get();
        double turn = turnInput.get();

        double leftPower = forward + turn;
        double rightPower = forward - turn;

        double max = Math.max(Math.abs(leftPower), Math.abs(rightPower));
        if (max > 1.0) {
            leftPower /= max;
            rightPower /= max;
        }

        drive.setPowers(leftPower, rightPower);
    }
    @Override
    public boolean isFinished() {
        return false;
    }


}
