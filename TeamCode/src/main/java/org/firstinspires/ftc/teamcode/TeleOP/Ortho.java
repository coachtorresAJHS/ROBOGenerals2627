package org.firstinspires.ftc.teamcode.TeleOP;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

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
    @Override
    public void init() {
        trollie.init(hardwareMap);
        M.init(hardwareMap);
        O.init(hardwareMap);
        S.init(hardwareMap);


    }

    @Override
    public void loop() {
        double CurPos [] = O.getPosition();
        double X_Pos = CurPos[0];
        double Y_pos = CurPos [1];
        //double tickspersec = M.launcher.getVelocity();
        //double rpm = (tickspersec/28)*60;
        //telemetry.addData("RPM",rpm);
        telemetry.addData("XPos:",X_Pos);
        telemetry.addData("YPos", Y_pos);


        trollie.drive(-gamepad1.left_stick_y,gamepad1.left_stick_x, gamepad1.right_stick_x);
        //M.L(gamepad2.right_trigger);
        //SHOOTING POWER BY RPM USING PLAYER 2 CONTROLS
        double tickspersec = M.launcher.getVelocity();
        double rpm = calculateRpm(tickspersec);
        telemetry.addData("RPM",rpm);
        if (gamepad2.a) {shoot(2400);}
        if (gamepad2.y) {shoot(2300);}
        if (gamepad2.b) {shoot(2200);}
        if (gamepad2.x) {shoot(2100);}
        if (gamepad2.dpad_right) {shoot(2000);}
        if (gamepad2.dpad_left) {shoot(1900);}
        if (gamepad2.dpad_up) {shoot(1800);}
        if (gamepad2.dpad_down) {shoot(1700);}
        if (gamepad2.right_bumper) {shoot(0);}

        // PLAYER 1 CONTROLS

        M.IT(-gamepad1.left_trigger);
        if (gamepad1.y){
            shoot(2100);
        }

        if (gamepad1.right_trigger!=0){
            M.T(-1);
        } else if (gamepad1.right_bumper){
            M.T(1);
        } else {
            M.T(0);
        }

        // S.S3(0.88);// 1 is all the way to the floor  half is .88 up is 0.7
        // S.S4(0.12); // 0 is all the way to the floor up is .3  half is .12
        if (gamepad1.x) { // rasie
           S.S3(0.28);
           S.S4(0.57);
        }
        if (gamepad1.b) {
            S.S3(0.44); // port 2 black right
            S.S4(0.39); // port 3 white left
        }
       // if (gamepad1.x) { //  half way
         //   S.S3(.22);
          //  S.S4(.1);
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

