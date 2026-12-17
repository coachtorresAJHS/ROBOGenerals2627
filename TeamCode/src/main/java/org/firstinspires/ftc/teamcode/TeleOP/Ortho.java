package org.firstinspires.ftc.teamcode.TeleOP;

import static android.os.SystemClock.sleep;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.background.AprilTagWebcame;
import org.firstinspires.ftc.teamcode.background.Motor;
import org.firstinspires.ftc.teamcode.background.OTOS;
import org.firstinspires.ftc.teamcode.background.Robot_drive;
import org.firstinspires.ftc.teamcode.background.Servooo;

@TeleOp
public class Ortho extends OpMode {
    Robot_drive trollie = new Robot_drive();
    Motor M = new Motor();
    OTOS O = new OTOS();
    Servooo S = new Servooo();
    AprilTagWebcame Webcam = new AprilTagWebcame();
    double SetRPM = 0;
    @Override
    public void init() {
        trollie.init(hardwareMap);
        M.init(hardwareMap);
        O.init(hardwareMap);
        S.init(hardwareMap);
        Webcam.init(hardwareMap,this.telemetry);



    }

    @Override
    public void loop() {
        double CurPos [] = O.getPosition();
        double X_Pos = CurPos[0];
        double Y_pos = CurPos [1];
        double LPos = S.LSAB.getPosition();
        double RPos = S.RSAB.getPosition();
        //double tickspersec = M.launcher.getVelocity();
        //double rpm = (tickspersec/28)*60;
        //telemetry.addData("RPM",rpm);
        telemetry.addData("XPos:",X_Pos);
        telemetry.addData("YPos", Y_pos);
        telemetry.addData("LeftArm",LPos);
        telemetry.addData("LRightArm",RPos);
        Webcam.displayTelemetru();


        trollie.drive(-gamepad1.left_stick_y,gamepad1.left_stick_x, gamepad1.right_stick_x);
        //M.L(gamepad2.right_trigger);
        //SHOOTING POWER BY RPM USING PLAYER 2 CONTROLS
        double tickspersec = M.launcher.getVelocity();
        double rpm = calculateRpm(tickspersec);
        telemetry.addData("RPM",rpm);
        shoot(SetRPM);
        if (gamepad2.a) {
            SetRPM = SetRPM + 50;
            sleep(3000);
        }
        if (gamepad2.y) {SetRPM = 1600;}
        if (gamepad2.right_bumper) {shoot(0);}

        // PLAYER 1 CONTROLS

        M.IT(-gamepad1.left_trigger);
        if (gamepad1.y){
            SetRPM = 2100;
        }

        if (gamepad1.right_trigger!=0){
            M.T(-1);
        } else if (gamepad1.right_bumper){
            M.T(1);
        } else {
            M.T(0);
        }


        if (gamepad1.x) { // raise
            S.ABUp();
        }
        if (gamepad1.b) {
            S.ABDown();
        }
       // if (gamepad1.x) { //  half way
         //   S.S3(.22);
          //  S.RSAB(.1);
        }
    private double calculateRpm (double tickspersec){
        double rpm = (tickspersec/28)*60;
        return rpm;
    }
    private void shoot(double setRpm){
        double setVelocity = calculateTicks(setRpm);
        M.launcher.setVelocity(setVelocity);
        double CurrentVelocity = M.launcher.getVelocity();
        double currentRpm = calculateRpm(CurrentVelocity);
        //  double setRpm = calculateRpm(SetVelocity);
        telemetry.addData("currentRpm",currentRpm);
        telemetry.addData("setRpm",setRpm);
    }
    private double calculateTicks (double Rpm){
        double tickspersec = (Rpm*28)/60;
        return tickspersec;
    }





    }

