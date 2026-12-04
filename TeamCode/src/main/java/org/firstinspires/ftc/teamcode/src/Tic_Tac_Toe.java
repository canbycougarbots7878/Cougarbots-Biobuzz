package org.firstinspires.ftc.teamcode.src;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.lib.SmartDriveBase;

@SuppressWarnings("unused")
@TeleOp(name="Tic Tac Toe", group="Basic")
public class Tic_Tac_Toe extends LinearOpMode {
    SmartDriveBase drive_base;
    boolean attarget1 = false;
    int row = 2;
    int collum = 2;
    String[][] Board = {{"        R 1 ", "R 2 ", "R 3 "}, {"      ","      ","  "}, {"       ---------------------"}, {"      ","      ","  "}, {"      ","      ","  "}};
    @Override
    public void runOpMode() {

        waitForStart();

        while (opModeIsActive()) {

            if (gamepad1.dpadUpWasPressed()){
                row -= 1;
            } else if (gamepad1.dpadDownWasPressed()) {
                row += 1;
            }
            if (gamepad1.dpadLeftWasPressed()){
                collum -= 1;
            } else if (gamepad1.dpadRightWasPressed()) {
                collum += 1;
            }
            if (row > 3){
                row = 3;
            }
            if (row < 1){
                row = 1;
            }
            if (collum > 3){
                collum = 3;
            }
            if (collum < 1){
                collum = 1;
            }

            Print_Board(Board);
            telemetry.addData("selected row", row);
            telemetry.addData("selected collum",collum);
            telemetry.update();


        }

    }
    public void Print_Board(String[][] board){
        telemetry.addLine(String.join(" ", board[0]));
        telemetry.addLine(String.join("", board[2]));
        telemetry.addLine(" C 1 " + String.join("| ", board[1]));
        telemetry.addLine(" C 2 " + String.join("| ", board[3]));
        telemetry.addLine(" C 3 " + String.join("| ", board[4]));
    }

}
