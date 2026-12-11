package org.firstinspires.ftc.teamcode.src;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@SuppressWarnings("unused")
@TeleOp(name="factorial", group="Basic")
public class factorial extends LinearOpMode {
    int number = 0;
    int other_number = 0;

    @Override
    public void runOpMode() {
        waitForStart();
        while (opModeIsActive()) {

            if (gamepad1.dpadUpWasPressed()){
               number ++;
            }
            if (gamepad1.dpadDownWasPressed()){
                number --;
            }
            if (number < 1){
                number = 10;
            }
            if (number > 10){
                number = 1;
            }
            if (gamepad1.bWasPressed()){
                if (other_number == 1){
                    telemetry.addData("number",number);
                }
            }
            else {
                other_number = number;
                number = number * other_number;
            }
        }
    }
}
//pumpkin