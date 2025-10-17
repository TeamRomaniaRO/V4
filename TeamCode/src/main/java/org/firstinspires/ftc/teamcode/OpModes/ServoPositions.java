package org.firstinspires.ftc.teamcode.OpModes;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.hardware.ServoEx;

@TeleOp(name="ServoPositions", group = "Tuning")
public class ServoPositions extends OpMode {
    private ServoEx gateLeft, gateRight, armLeft, armRight;
    private double gatePos = 0.5;
    private double armPos = 0.5;
    private boolean wasPressed = false;
    private boolean wasShapePressed = false;

    @Override
    public void init() {
        gateLeft = new ServoEx(hardwareMap, "gateLeft");
        gateRight  = new ServoEx(hardwareMap, "gateRight");
        armLeft = new ServoEx(hardwareMap, "armLeft");
        armRight = new ServoEx(hardwareMap, "armRight");
        armLeft.setInverted(true);
        gateLeft.setInverted(true);
        updateServos();
    }

    @Override
    public void loop() {
        handleGateControls();
        handleArmControls();
        updateServos();
        telemetry.addData("gatePos", gatePos);
        telemetry.addData("armPos", armPos);
        telemetry.update();
    }

    private void handleGateControls() {
        if (gamepad1.dpad_up && !wasPressed) {
            gatePos += 0.1;
            wasPressed = true;
        } else if (gamepad1.dpad_down && !wasPressed) {
            gatePos -= 0.1;
            wasPressed = true;
        } else if (gamepad1.dpad_left && !wasPressed) {
            gatePos += 0.01;
            wasPressed = true;
        } else if (gamepad1.dpad_right && !wasPressed) {
            gatePos -= 0.01;
            wasPressed = true;
        }
        if (!gamepad1.dpad_up && !gamepad1.dpad_down && !gamepad1.dpad_left && !gamepad1.dpad_right) {
            wasPressed = false;
        }
    }

    private void handleArmControls() {
        if (gamepad1.triangle && !wasShapePressed) {
            armPos += 0.1;
            wasShapePressed = true;
        } else if (gamepad1.cross && !wasShapePressed) {
            armPos -= 0.1;
            wasShapePressed = true;
        } else if (gamepad1.square && !wasShapePressed) {
            armPos += 0.01;
            wasShapePressed = true;
        } else if (gamepad1.circle && !wasShapePressed) {
            armPos -= 0.01;
            wasShapePressed = true;
        }
        if (!gamepad1.circle && !gamepad1.cross && !gamepad1.square && !gamepad1.triangle) {
            wasShapePressed = false;
        }
    }

    private void updateServos() {
        armLeft.set(armPos);
        armRight.set(armPos);
        gateLeft.set(gatePos);
        gateRight.set(gatePos);
    }
}
