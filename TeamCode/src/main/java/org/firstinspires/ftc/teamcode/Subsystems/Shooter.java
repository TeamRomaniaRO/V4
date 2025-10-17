package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.controller.PIDController;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

public class Shooter extends SubsystemBase {

    private final MotorEx shooterLeft, shooterRight;
    private final PIDController pid;

    public static final double LOW_RPM = 1000;
    public static final double HIGH_RPM = 2500;

    private final double MAX_RPM = 6000.0;

    private double targetRPM = 0;
    private boolean pidActive = false;

    // smoothing + ramping state
    private double filteredNormalizedRPM = 0.0;
    private double lastAppliedPower = 0.0;
    private long lastNano = System.nanoTime();

    // tuning knobs
    private final double kP_norm = 1.0;
    private final double kI_norm = 0.05;
    private final double kD_norm = 0.001;
    private final double kFF = 1.0;
    private final double filterAlpha = 0.25; // 0.01, higher = less smoothing
    private final double maxPowerRate = 2.0; // max change in power per second (units/sec)

    public Shooter(HardwareMap hardwareMap) {
        shooterLeft = new MotorEx(hardwareMap, "shooterLeft");
        shooterRight = new MotorEx(hardwareMap, "shooterRight");

        shooterLeft.setRunMode(Motor.RunMode.RawPower);
        shooterRight.setRunMode(Motor.RunMode.RawPower);

        shooterLeft.setZeroPowerBehavior(Motor.ZeroPowerBehavior.FLOAT);
        shooterRight.setZeroPowerBehavior(Motor.ZeroPowerBehavior.FLOAT);

        shooterLeft.setInverted(true);

        pid = new PIDController(kP_norm, kI_norm, kD_norm);
        pid.reset();
    }

    @Override
    public void periodic() {
        long now = System.nanoTime();
        double dt = Math.max(1e-6, (now - lastNano) / 1e9);
        lastNano = now;

        if (!pidActive || targetRPM <= 0.0) {
            lastAppliedPower = 0.0;
            filteredNormalizedRPM = 0.0;
            pid.reset();
            shooterLeft.set(0.0);
            shooterRight.set(0.0);
            return;
        }

        double currentRPM = getAverageRPM(); // in RPM
        double currentNorm = currentRPM / MAX_RPM;
        filteredNormalizedRPM = (1.0 - filterAlpha) * filteredNormalizedRPM + filterAlpha * currentNorm;

        double targetNorm = Math.min(1.0, Math.max(0.0, targetRPM / MAX_RPM));

        double correctionNorm = pid.calculate(filteredNormalizedRPM, targetNorm);

        double ff = kFF * targetNorm;

        double rawPower = ff + correctionNorm;

        rawPower = Math.max(-1.0, Math.min(1.0, rawPower));

        double maxDelta = maxPowerRate * dt;
        double delta = rawPower - lastAppliedPower;
        if (delta > maxDelta) delta = maxDelta;
        else if (delta < -maxDelta) delta = -maxDelta;

        double appliedPower = lastAppliedPower + delta;
        appliedPower = Math.max(-1.0, Math.min(1.0, appliedPower));

        shooterLeft.set(appliedPower);
        shooterRight.set(appliedPower);

        lastAppliedPower = appliedPower;
    }

    public void setLowRPM() {
        targetRPM = LOW_RPM;
        pid.reset();
        pidActive = true;
    }

    public void setHighRPM() {
        targetRPM = HIGH_RPM;
        pid.reset();
        pidActive = true;
    }

    public void stop() {
        pidActive = false;
        targetRPM = 0.0;
        pid.reset();
        lastAppliedPower = 0.0;
        filteredNormalizedRPM = 0.0;
        shooterLeft.set(0.0);
        shooterRight.set(0.0);
    }

    public double getAverageRPM() {
        return (getLeftRPM() + getRightRPM()) / 2.0;
    }

    public double getRightRPM() {
        double cpr = shooterRight.getCPR();
        double velocityTicksPerSec = shooterRight.getVelocity();
        return (velocityTicksPerSec * 60.0) / cpr;
    }

    public double getLeftRPM() {
        double cpr = shooterLeft.getCPR();
        double velocityTicksPerSec = shooterLeft.getVelocity();
        return (velocityTicksPerSec * 60.0) / cpr;
    }
}
