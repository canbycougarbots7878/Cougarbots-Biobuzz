package org.firstinspires.ftc.teamcode.src;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.teamcode.lib.SmartDriveBase;

import java.util.Objects;

@SuppressWarnings("unused")
@TeleOp(name="Tic Tac Toe", group="Basic")
public class Tic_Tac_Toe extends LinearOpMode {
    SmartDriveBase drive_base;
    boolean attarget1 = false;
    int row = 2;
    int collum = 2;
    String Player_turn = "player1";
    String[][] Board = {{"        C 1 ", "C 2 ", "C 3 "}, {"       -----+----+-----"}, {"       -----+----+-----"}, {"      ","      ","  "}, {"      ","      ","  "}, {"      ","      ","  "}};
    @Override
    public void runOpMode() {

        waitForStart();
        Gamepad active_gamepad = null;

        while (opModeIsActive()) {
            if (Objects.equals(Player_turn, "player1")){
                active_gamepad = gamepad1;
            }else{
                active_gamepad = gamepad2;
            }

            if (Objects.equals(Board[3][0], "      ") && row == 1 && collum == 1 && gamepad1.xWasPressed() && active_gamepad == gamepad1){
                Board[3][0] = "  x  ";
            }else if (Objects.equals(Board[3][1], "      ") && row == 1 && collum == 2 && gamepad1.xWasPressed() && active_gamepad == gamepad1) {
                Board[3][0] = "  x  ";
            }

            if (gamepad1.xWasPressed() || gamepad1.aWasPressed()){
                Player_turn = "player2";
            } else if (gamepad2.xWasPressed() || gamepad2.aWasPressed()) {
                Player_turn = "player1";
            }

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
            if (gamepad2.dpadUpWasPressed()){
                row -= 1;
            } else if (gamepad2.dpadDownWasPressed()) {
                row += 1;
            }
            if (gamepad2.dpadLeftWasPressed()){
                collum -= 1;
            } else if (gamepad2.dpadRightWasPressed()) {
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
        telemetry.addLine(" R 1 " + String.join("| ", board[3]));
        telemetry.addLine(String.join("", board[1]));
        telemetry.addLine(" R 2 " + String.join("| ", board[4]));
        telemetry.addLine(String.join("", board[2]));
        telemetry.addLine(" R 3 " + String.join("| ", board[5]));
    }

}
