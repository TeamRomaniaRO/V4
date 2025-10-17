package org.firstinspires.ftc.teamcode.OpModes;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.controller.PIDController;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

@TeleOp(name = "Shooter PID Tuner", group = "Tuning")
public class ShooterPID extends OpMode {

    private MotorEx shooterLeft, shooterRight;
    private PIDController pid;

    private double P = 0.003, I = 0.0001, D = 0.0001;

    private double targetRPM = 0;
    private final double maxRPM = 1200;
    private final double rampRate = 200; // RPM per second

    private boolean lastRightBumper = false;
    private boolean lastLeftBumper = false;
    private boolean lastCross = false;
    private boolean lastTriangle = false;
    private boolean lastDpadUp = false;
    private boolean lastDpadDown = false;

    @Override
    public void init() {
        shooterLeft = new MotorEx(hardwareMap, "shooterLeft");
        shooterRight = new MotorEx(hardwareMap, "shooterRight");

        shooterLeft.setZeroPowerBehavior(Motor.ZeroPowerBehavior.FLOAT);
        shooterRight.setZeroPowerBehavior(Motor.ZeroPowerBehavior.FLOAT);

        shooterLeft.setInverted(true);

        shooterLeft.setRunMode(Motor.RunMode.VelocityControl);
        shooterRight.setRunMode(Motor.RunMode.VelocityControl);

        pid = new PIDController(P, I, D);
    }

    @Override
    public void loop() {
        if (gamepad1.right_bumper && !lastRightBumper) P += 0.001;
        if (gamepad1.left_bumper && !lastLeftBumper) P -= 0.001;
        if (gamepad1.triangle && !lastTriangle) I += 0.0001;
        if (gamepad1.cross && !lastCross) I -= 0.0001;
        if (gamepad1.dpad_up && !lastDpadUp) D += 0.0005;
        if (gamepad1.dpad_down && !lastDpadDown) D -= 0.0005;

        pid.setPID(P, I, D);

        lastRightBumper = gamepad1.right_bumper;
        lastLeftBumper = gamepad1.left_bumper;
        lastTriangle = gamepad1.triangle;
        lastCross = gamepad1.cross;
        lastDpadUp = gamepad1.dpad_up;
        lastDpadDown = gamepad1.dpad_down;

        targetRPM = Math.min(maxRPM, getRuntime() * rampRate);

        double cpr = 560.0; // encoder counts per revolution
        double currentRPM = (shooterLeft.getVelocity() * 60.0) / cpr;

        double pidOutputRPM = pid.calculate(currentRPM, targetRPM);

        double targetTicksPerSec = (currentRPM + pidOutputRPM) * cpr / 60.0;

        shooterLeft.set(targetTicksPerSec);
        shooterRight.set(targetTicksPerSec);

        telemetry.addData("P", P);
        telemetry.addData("I", I);
        telemetry.addData("D", D);
        telemetry.addData("Target RPM", targetRPM);
        telemetry.addData("Current RPM", currentRPM);
        telemetry.addData("PID Output (RPM)", pidOutputRPM);
        telemetry.addData("Motor Ticks/sec", targetTicksPerSec);
        telemetry.update();
    }
}
