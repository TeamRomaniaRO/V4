package org.firstinspires.ftc.teamcode.OpModes;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.seattlesolvers.solverslib.command.CommandBase;
import com.seattlesolvers.solverslib.command.CommandScheduler;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;
import com.seattlesolvers.solverslib.gamepad.ButtonReader;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;
import com.seattlesolvers.solverslib.gamepad.ToggleButtonReader;
import com.seattlesolvers.solverslib.gamepad.TriggerReader;

import org.firstinspires.ftc.teamcode.Commands.ArmsCommands.ArmsClose;
import org.firstinspires.ftc.teamcode.Commands.ArmsCommands.ArmsGuideBarriers;
import org.firstinspires.ftc.teamcode.Commands.ArmsCommands.ArmsPushBarriers;
import org.firstinspires.ftc.teamcode.Commands.ConstantCommands.DriveCommand;
import org.firstinspires.ftc.teamcode.Commands.ConstantCommands.LiftCommand;
import org.firstinspires.ftc.teamcode.Commands.GateCommands.GateCloseCommand;
import org.firstinspires.ftc.teamcode.Commands.GateCommands.GateOpenCommand;
import org.firstinspires.ftc.teamcode.Commands.IndexerCommands.IndexerRunHigh;
import org.firstinspires.ftc.teamcode.Commands.IndexerCommands.IndexerRunLow;
import org.firstinspires.ftc.teamcode.Commands.IndexerCommands.IndexerRunReversedHigh;
import org.firstinspires.ftc.teamcode.Commands.IndexerCommands.IndexerRunReversedLow;
import org.firstinspires.ftc.teamcode.Commands.IntakeCommands.IntakeOnCommand;
import org.firstinspires.ftc.teamcode.Commands.IntakeCommands.IntakeReverseCommand;
import org.firstinspires.ftc.teamcode.Commands.ShooterCommands.ShooterHighCommand;
import org.firstinspires.ftc.teamcode.Commands.ShooterCommands.ShooterLowCommand;
import org.firstinspires.ftc.teamcode.Subsystems.Arms;
import org.firstinspires.ftc.teamcode.Subsystems.Drive;
import org.firstinspires.ftc.teamcode.Subsystems.Gate;
import org.firstinspires.ftc.teamcode.Subsystems.Indexer;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.Lift;
import org.firstinspires.ftc.teamcode.Subsystems.Shooter;

import java.util.function.Supplier;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name = "TeleOp", group = "TeleOp")
public class TeleOp extends OpMode {

    private Drive drive;
    private Arms arms;
    private Intake intake;
    private Gate gate;
    private Indexer indexer;
    private Shooter shooter;
    private Lift lift;
    private GamepadEx gamepad;

    private DriveCommand arcadeDrive;

    private GateCloseCommand gateCloseCommand;
    private GateOpenCommand gateOpenCommand;
    private ShooterLowCommand lowShooterCommand;
    private ShooterHighCommand highShooterCommand;
    private ArmsPushBarriers armsPushBarriers;
    private ArmsGuideBarriers armsGuideBarriers;
    private ArmsClose armsClose;
    private ToggleButtonReader cross, leftBumper, rightBumper, touchpad;
    private ButtonReader armOpenButton, armCloseButton, indexerButton, gateOpen, gateClose;

    private boolean intakeOn = false;
    private boolean intakeReversed = false;
    private int armState = 0;
    private boolean trianglePrevState = false;
    private CommandBase indexerManual = null;
    private CommandBase currentIntakeCommand = null;

    @Override
    public void init() {
        CommandScheduler.getInstance().reset();
        drive = new Drive(hardwareMap);
        arms = new Arms(hardwareMap);
        intake = new Intake(hardwareMap);
        gate = new Gate(hardwareMap);
        indexer = new Indexer(hardwareMap);
        shooter = new Shooter(hardwareMap);
        lift = new Lift(hardwareMap);

        gamepad = new GamepadEx(gamepad1);
        CommandScheduler.getInstance().enable();


        gateCloseCommand = new GateCloseCommand(gate);
        gateOpenCommand = new GateOpenCommand(gate);

        lowShooterCommand = new ShooterLowCommand(shooter);
        highShooterCommand = new ShooterHighCommand(shooter);
        armsClose = new ArmsClose(arms);
        armsGuideBarriers = new ArmsGuideBarriers(arms);
        armsPushBarriers = new ArmsPushBarriers(arms);

        cross = new ToggleButtonReader(gamepad, GamepadKeys.Button.CROSS);
        leftBumper = new ToggleButtonReader(gamepad, GamepadKeys.Button.LEFT_BUMPER);
        rightBumper = new ToggleButtonReader(gamepad, GamepadKeys.Button.RIGHT_BUMPER);
        touchpad = new ToggleButtonReader(gamepad, GamepadKeys.Button.TOUCHPAD);
        armOpenButton = new ButtonReader(gamepad, GamepadKeys.Button.CIRCLE);
        armCloseButton = new ButtonReader(gamepad, GamepadKeys.Button.SQUARE);
        indexerButton = new ButtonReader(gamepad, GamepadKeys.Button.TRIANGLE);
        gateClose = new ButtonReader(gamepad, GamepadKeys.Button.LEFT_STICK_BUTTON);
        gateOpen = new ButtonReader(gamepad, GamepadKeys.Button.RIGHT_STICK_BUTTON);


        arcadeDrive = new DriveCommand(drive, () -> -gamepad.getLeftY(), () -> -gamepad.getRightX());
        Supplier<Double> leftTrigger = () -> gamepad.getTrigger(GamepadKeys.Trigger.LEFT_TRIGGER);
        Supplier<Double> rightTrigger = () -> gamepad.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER);
        CommandScheduler.getInstance().setDefaultCommand(
                lift,
                new LiftCommand(lift, leftTrigger, rightTrigger)
        );
        arcadeDrive.schedule(false);
    }

    @Override
    public void loop() {
        CommandScheduler.getInstance().run();

        armOpenButton.readValue();
        armCloseButton.readValue();
        indexerButton.readValue();
        cross.readValue();
        touchpad.readValue();
        leftBumper.readValue();
        rightBumper.readValue();
        gateClose.readValue();
        gateOpen.readValue();

        if (leftBumper.stateJustChanged() && leftBumper.getState()) {
            if (highShooterCommand != null && highShooterCommand.isScheduled()) highShooterCommand.cancel();

            if (lowShooterCommand == null || !lowShooterCommand.isScheduled()) {
                lowShooterCommand = new ShooterLowCommand(shooter);
                lowShooterCommand.schedule();
            } else {
                lowShooterCommand.cancel();
            }
        }

        if (rightBumper.stateJustChanged() && rightBumper.getState()) {
            if (lowShooterCommand != null && lowShooterCommand.isScheduled()) lowShooterCommand.cancel();

            if (highShooterCommand == null || !highShooterCommand.isScheduled()) {
                highShooterCommand = new ShooterHighCommand(shooter);
                highShooterCommand.schedule();
            } else {
                highShooterCommand.cancel();
            }
        }

        boolean trianglePressed = indexerButton.isDown();

        if (trianglePressed && !trianglePrevState) {
            cancelIntakeIndexerCommands();
            indexerManual = intakeReversed ? new IndexerRunReversedHigh(indexer) : new IndexerRunHigh(indexer);
            indexerManual.schedule();
        }

        if (!trianglePressed && trianglePrevState) {
            if (indexerManual != null && indexerManual.isScheduled()){
                indexerManual.cancel();
                indexerManual = null;
                new IntakeOnCommand(intake).withTimeout(800).schedule();

            }

        }
        trianglePrevState = trianglePressed;

        if (armOpenButton.wasJustPressed()) {
            armState++;
            if (armState > 2) armState = 1;
        }
        if (armCloseButton.wasJustPressed()) {
            armState = 0;
        }
        if(gateClose.wasJustPressed() && !gateCloseCommand.isScheduled()){
            gateOpenCommand.cancel();
            gateCloseCommand.schedule();
        }
        if(gateOpen.wasJustPressed() && !gateOpenCommand.isScheduled()){
            gateCloseCommand.cancel();
            gateOpenCommand.schedule();
        }
        switch (armState) {
            case 0:
                armsGuideBarriers.cancel();
                armsPushBarriers.cancel();
                if (!armsClose.isScheduled()) armsClose.schedule();
                break;
            case 1:
                armsClose.cancel();
                armsPushBarriers.cancel();
                if (!armsGuideBarriers.isScheduled()) armsGuideBarriers.schedule();
                break;
            case 2:
                armsClose.cancel();
                armsGuideBarriers.cancel();
                if (!armsPushBarriers.isScheduled()) armsPushBarriers.schedule();
                break;
        }

        if (touchpad.stateJustChanged() && touchpad.getState()) {
            intakeReversed = !intakeReversed;
        }

        if (cross.stateJustChanged() && cross.getState()) {
            if (!intakeOn) {
                cancelIntakeIndexerCommands();
                if (intakeReversed) {
                    currentIntakeCommand = buildIntakeAndIndexerReversedGroup();
                } else {
                    currentIntakeCommand = buildIntakeAndIndexerGroup();
                }
                currentIntakeCommand.schedule();
                intakeOn = true;
            } else {
                if (currentIntakeCommand != null && currentIntakeCommand.isScheduled()) {
                    currentIntakeCommand.cancel();
                    currentIntakeCommand = null;
                }
                intakeOn = false;

                if (!intakeReversed) new WaitCommand(50).andThen(buildIntakeAutomation()).schedule();
            }
        }

        telemetry.addData("Arm Pos", arms.getPos());
        telemetry.addData("Target Pos", arms.getTargetPos());
        telemetry.addData("Arm State", armState);
        telemetry.addData("Intake Reversed", intakeReversed);
        telemetry.update();
    }

    private void cancelIntakeIndexerCommands() {
        if (indexerManual != null && indexerManual.isScheduled()) indexerManual.cancel();
        if (currentIntakeCommand != null && currentIntakeCommand.isScheduled()) currentIntakeCommand.cancel();
        currentIntakeCommand = null;
    }
    private ParallelCommandGroup buildIntakeAndIndexerGroup() {
        return new ParallelCommandGroup(
                new IntakeOnCommand(intake),
                new IndexerRunLow(indexer)
        );
    }
    private ParallelCommandGroup buildIntakeAndIndexerReversedGroup() {
        return new ParallelCommandGroup(
                new IntakeReverseCommand(intake),
                new IndexerRunReversedLow(indexer)
        );
    }

    private ShooterLowCommand buildLowShooterCommand(){
        return new ShooterLowCommand(shooter);
    }
    private ShooterHighCommand buildHighShooterCommand(){
        return new ShooterHighCommand(shooter);
    }

    private SequentialCommandGroup buildIntakeAutomation() {
        return new SequentialCommandGroup(
                new ParallelCommandGroup(
                        new IndexerRunReversedHigh(indexer),
                        new IntakeReverseCommand(intake)
                ).withTimeout(300),
                new IntakeOnCommand(intake).withTimeout(500)
        );
    }

}

