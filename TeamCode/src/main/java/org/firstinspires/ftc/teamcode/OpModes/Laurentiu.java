package org.firstinspires.ftc.teamcode.OpModes;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

@TeleOp(name="Laurentiu", group="TeleOp")
public class Laurentiu extends OpMode {
    private MotorEx leftFront, leftBack, rightFront, rightBack;
    private GamepadEx gamepad;

    @Override
    public void init() {
        leftFront = new MotorEx(hardwareMap, "leftFront");
        leftBack = new MotorEx(hardwareMap, "leftBack");
        rightFront = new MotorEx(hardwareMap, "rightFront");
        rightBack = new MotorEx(hardwareMap, "rightBack");

        gamepad = new GamepadEx(gamepad1);

        // Run modes
        leftFront.setRunMode(Motor.RunMode.RawPower);
        leftBack.setRunMode(Motor.RunMode.RawPower);
        rightFront.setRunMode(Motor.RunMode.RawPower);
        rightBack.setRunMode(Motor.RunMode.RawPower);

        // Zero power behavior
        leftFront.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        leftBack.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        rightFront.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        rightBack.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);


        rightFront.setInverted(true);
        rightBack.setInverted(true);
    }

    @Override
    public void loop() {

        double y = -gamepad1.left_stick_y; // Remember, Y stick is reversed!
        double x = gamepad1.left_stick_x;
        double rx = gamepad1.right_stick_x;

        double lfp  = y + x + rx;
        double lbp   = y + x - rx;
        double rfp = y - x - rx;
        double rbp  = y - x + rx;

        leftFront.set(lfp);
        leftBack.set(lbp);
        rightFront.set(rfp);
        rightBack.set(rbp);

    }
}
