package org.firstinspires.ftc.teamcode.src;

import static java.lang.Math.sqrt;

import com.qualcomm.hardware.sparkfun.SparkFunOTOS;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;
import java.util.concurrent.TimeUnit;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;
import org.firstinspires.ftc.teamcode.lib.DriveBase;
import org.firstinspires.ftc.teamcode.lib.Positioning;

import java.util.concurrent.TimeUnit;

@TeleOp(name="Otos Reader", group="Basic")
public class OtosReader extends LinearOpMode {
    Positioning positioning;
    int ticks = 0;
    @Override
    public void runOpMode() {
        positioning = new Positioning(hardwareMap);
        SparkFunOTOS.Version hwVersion = new SparkFunOTOS.Version();
        SparkFunOTOS.Version fwVersion = new SparkFunOTOS.Version();
        positioning.otos.getVersionInfo(hwVersion, fwVersion);
        waitForStart();
        while (opModeIsActive()) {
            SparkFunOTOS.Pose2D pose = positioning.getPose();
            YawPitchRollAngles angles = positioning.getOrientation();

            if(gamepad1.xWasPressed()) {
                positioning.otos.resetTracking();
            }
            if(gamepad1.yWasPressed()) {
                positioning.otos.calibrateImu();
            }

            telemetry.addLine("----- OTOS -----");
            telemetry.addData("x",pose.x);
            telemetry.addData("y",pose.y);
            telemetry.addData("h", pose.h);
            telemetry.addLine("----- IMU -----");
            telemetry.addData("yaw",angles.getYaw());
            telemetry.addData("ticks", ticks);
            telemetry.addData("hardware version",hwVersion);
            telemetry.addData("firmware Version", fwVersion);
            ticks++;
            telemetry.update();
        }
    }
}
