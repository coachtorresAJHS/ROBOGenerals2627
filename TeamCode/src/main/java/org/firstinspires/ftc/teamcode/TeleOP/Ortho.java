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
        double tickspersec = M.launcher.getVelocity();
        double rpm = (tickspersec/28)*60;
        telemetry.addData("RPM",rpm);
        telemetry.addData("XPos:",X_Pos);
        telemetry.addData("YPos", Y_pos);


        trollie.drive(-gamepad1.left_stick_y,gamepad1.left_stick_x, gamepad1.right_stick_x);
        //M.L(gamepad2.right_trigger);
        M.IT(-gamepad2.left_trigger);
        if (gamepad2.a){
            M.L(0.415);
        }
        if (gamepad2.b){
            M.L(0.42);
        }
        if (gamepad2.x){
            M.L(0.43);
        }
        if (gamepad2.y){
            M.L(0.41);
        }
        if (gamepad2.dpad_up){
            M.L(0.39);}
        if (gamepad2.dpad_down){
            M.L(0.40);}
        if (gamepad2.dpad_left){
            M.L(0.37);}
        if (gamepad2.dpad_right) {
            M.L(0.38);
        }
        if (gamepad2.left_bumper)
            M.L(0);
        if (gamepad2.right_bumper)
            M.T(-1);

        telemetry.addData("rightTriger", gamepad2.right_trigger);
        M.T(gamepad2.right_trigger);
       // S.S3(0.88);// 1 is all the way to the floor  half is .88 up is 0.7
        // S.S4(0.12); // 0 is all the way to the floor up is .3  half is .12
        if (gamepad1.y) { // rasie
           S.S3(0.28);
           S.S4(0.57);
        }
        if (gamepad1.a) {
            S.S3(0.44); // port 2 black right
            S.S4(0.39); // port 3 white left
        }
       // if (gamepad1.x) { //  half way
         //   S.S3(.22);
          //  S.S4(.1);
        }





    }

