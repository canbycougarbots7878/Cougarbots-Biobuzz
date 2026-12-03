package org.firstinspires.ftc.teamcode.src;

import static java.lang.Math.sqrt;

import com.qualcomm.hardware.sparkfun.SparkFunOTOS;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import org.firstinspires.ftc.teamcode.lib.SmartDriveBase;

@Autonomous(name="archer project", group="Basic")
public class archerautoproject extends LinearOpMode {
    SmartDriveBase drive_base = null;
    int step = 0;

    @Override
    public void runOpMode() {

        waitForStart();

        while (opModeIsActive()) {
            step += 1;


        }
        telemetry.addData("step", step);
        telemetry.update();

    }
    public double distance_to_target(){
        SparkFunOTOS.Pose2D pose = drive_base.positioning.getPose();
        double dx = drive_base.getTarget().x - pose.x;
        double dy = drive_base.getTarget().y - pose.y;
        return sqrt(dx*dx + dy*dy);

    }
}
