package org.firstinspires.ftc.teamcode.src;

import static java.lang.Math.atan2;
import static java.lang.Math.sqrt;

import com.qualcomm.hardware.sparkfun.SparkFunOTOS;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;
import java.util.concurrent.TimeUnit;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.robotcore.external.navigation.Position;
import org.firstinspires.ftc.teamcode.lib.DriveBase;
import org.firstinspires.ftc.teamcode.lib.Positioning;
import org.firstinspires.ftc.teamcode.lib.RMath;
import org.firstinspires.ftc.teamcode.lib.SmartDriveBase;
import org.firstinspires.ftc.vision.apriltag.AprilTagClusterDetection;

import java.util.concurrent.TimeUnit;

@TeleOp(name="Smart Drive Base Test", group="Basic")
public class SmartDriveBaseTest extends LinearOpMode {
    SmartDriveBase drive_base;

    @Override
    public void runOpMode() {
        drive_base = new SmartDriveBase(hardwareMap);
        drive_base.positioning.setPose(new SparkFunOTOS.Pose2D(0,0,1.5708));
        SparkFunOTOS.Pose2D aim_target = new SparkFunOTOS.Pose2D(0,0,0);

        waitForStart();
        while (opModeIsActive()) {
            AprilTagClusterDetection scoring = drive_base.positioning.lookForAprilTagCluster("BLUE SCORING");
            SparkFunOTOS.Pose2D pose = drive_base.positioning.getPose();

            double dx = aim_target.x - pose.x;
            double dy = aim_target.y - pose.y;
            double angle_to_target = Math.atan2(dy,dx);

            if(scoring != null) {
                telemetry.addLine("----- AprilTag -----");
                telemetry.addData("Bearing",scoring.ftcPose.bearing);
            }

            if(gamepad1.x) {
                drive_base.turn(-angle_to_target * 0.1);
            }

            if(gamepad1.y) {
                drive_base.positioning.setPose(new SparkFunOTOS.Pose2D(0,0,1.5708));
            }

            drive_base.moveWithController(gamepad1,!gamepad1.x);


            telemetry.addData("Angle to target",Math.atan2(dy,dx));

            telemetry.addLine("----- OTOS -----");
            telemetry.addData("X",pose.x);
            telemetry.addData("Y",pose.y);
            telemetry.addData("H",pose.h);
            telemetry.update();
        }
    }
    public double falloff(double x, double t) {
        double magnitude = Math.abs(x);
        double direction = Math.signum(x);
        return Math.min(1,magnitude/t) * direction;
    }
}
