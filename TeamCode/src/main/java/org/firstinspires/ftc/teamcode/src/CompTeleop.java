package org.firstinspires.ftc.teamcode.src;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import org.firstinspires.ftc.teamcode.lib.ServoLED;
//import math;
import org.firstinspires.ftc.teamcode.lib.SmartDriveBase;
import org.firstinspires.ftc.vision.apriltag.AprilTagClusterDetection;

@SuppressWarnings("unused")//not all tho
@TeleOp(name="Competition: TeleOp", group="Basic")
public class CompTeleop extends LinearOpMode {
    SmartDriveBase drive_base = null;
    DcMotor intake_motor = null;
    DcMotor transfer_motor = null;
    DcMotorEx launcher_motor = null;
    Servo stopper = null;

    ServoLED led = null;

    boolean prm_mode = true;
    int launcher_speed = 1200;
    boolean stopping = false;
    double stopper_close_position = 0;

    @Override
    public void runOpMode() {
        drive_base = new SmartDriveBase(hardwareMap);
        intake_motor = hardwareMap.get(DcMotor.class, "intake");
        intake_motor.setDirection(DcMotorSimple.Direction.REVERSE);
        transfer_motor = hardwareMap.get(DcMotor.class, "mover");
        launcher_motor = hardwareMap.get(DcMotorEx.class, "launcher");
        launcher_motor.setDirection(DcMotorSimple.Direction.REVERSE);
        stopper = hardwareMap.get(Servo.class, "stopper");
        led = hardwareMap.get(ServoLED.class, "led");
        waitForStart();
        while (opModeIsActive()) {
            if (gamepad1.xWasPressed()) {
                prm_mode = !prm_mode;
            }
            if (gamepad1.startWasPressed()) {
                drive_base.positioning.resetOrientation();
            }

            if (gamepad1.y) {
                AprilTagClusterDetection cluster = drive_base.positioning.lookForAprilTagCluster("BLUE SCORING");
                if (cluster != null) {
                    drive_base.turn(falloff(cluster.ftcPose.bearing, 30) * 0.4);
                }
            }

            if (prm_mode) {
                drive_base.globalMoveWithController(gamepad1, !gamepad1.y);
            } else {
                drive_base.moveWithController(gamepad1, !gamepad1.y);
            }

            if (gamepad1.rightTriggerWasPressed()) {
                launcher_motor.setVelocity(launcher_speed);
                if (launcher_motor.getVelocity() >= launcher_speed) {
                    led.setColor(0.500);
                } else {
                    led.setColor(0.278);
                }
            } else if (gamepad1.rightBumperWasPressed()) {
                launcher_motor.setPower(-0.5);
            } else if (gamepad1.rightBumperWasReleased() || gamepad1.rightTriggerWasReleased()) {
                launcher_motor.setVelocity(0);
            }

            if (gamepad1.leftTriggerWasPressed()) {
                transfer_motor.setPower(1);
                intake_motor.setPower(0.5);
            } else if (gamepad1.leftBumperWasPressed()) {
                transfer_motor.setPower(-1);
                intake_motor.setPower(-0.5);
            } else if (gamepad1.leftBumperWasReleased() || gamepad1.leftTriggerWasReleased()) {
                transfer_motor.setPower(0);
                intake_motor.setPower(0);
            }

            if (gamepad1.dpadUpWasPressed()) {
                launcher_speed += 10;
            }
            if (gamepad1.dpadDownWasPressed()) {
                launcher_speed -= 10;
            }
            if (gamepad1.bWasPressed()) {
                stopper.setPosition(gamepad1.right_trigger);
                stopping = !stopping;
            }
            if (launcher_motor.getVelocity() >= launcher_speed) {
                // Stopper should be down to block incoming balls
                stopper.setPosition(1);
                transfer_motor.setPower(1);
            } else {
                // Stopper should be up, and balls can pass through
                stopper.setPosition(stopper_close_position);
            }

            drive_base.positioning.telemetryPose(telemetry);
            telemetry.addData("Clusters Detected", drive_base.positioning.getAprilTagCount());
            telemetry.addData("Launcher Target Speed", launcher_speed);
            telemetry.addData("Launcher Current Speed", launcher_motor.getVelocity());
            telemetry.addData("Right Trigger", gamepad1.right_trigger);
            if (prm_mode) telemetry.addLine("Player Relative Movement");
            else telemetry.addLine("Robot Relative Movement");
            telemetry.update();
        }
    }

    public double falloff(double x, double t) {
        double magnitude = Math.abs(x);
        double direction = Math.signum(x);
        return Math.min(1, magnitude / t) * direction;
    }
}

//pumpkin