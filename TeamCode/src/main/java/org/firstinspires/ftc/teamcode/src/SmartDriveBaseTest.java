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

        waitForStart();
        while (opModeIsActive()) {
            drive_base.moveWithController(gamepad1,false);

            SparkFunOTOS.Pose2D pose = drive_base.positioning.getPose();
            double current_heading = drive_base.positioning.getOrientation().getYaw();
            double target_heading = Math.atan2(pose.y,pose.x);
            double delta = RMath.angleDifference(target_heading,current_heading);
            if(gamepad1.right_bumper) {
                drive_base.turn(falloff(delta,0.01)*0.4);
            }
            else {
                drive_base.turn(0);
            }

            drive_base.positioning.telemetryPose(telemetry);
            telemetry.addData("Heading",current_heading);
            telemetry.addData("Delta",delta);
            telemetry.update();
        }
    }
    public double falloff(double x, double t) {
        double magnitude = Math.abs(x);
        double direction = Math.signum(x);
        return Math.min(1,magnitude/t) * direction;
    }
}
