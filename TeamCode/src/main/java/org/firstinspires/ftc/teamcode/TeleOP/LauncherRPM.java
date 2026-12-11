package org.firstinspires.ftc.teamcode.TeleOP;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@TeleOp
public class LauncherRPM extends OpMode {

    private static final Logger log = LoggerFactory.getLogger(LauncherRPM.class);
    DcMotorEx launcher; //new DcMotorEx(hardwareMap)

        String state;
        double setRPM = 0;

        @Override
        public void init() {
            launcher = hardwareMap.get(DcMotorEx.class, "launcher");
            launcher.setDirection(DcMotor.Direction.FORWARD);
            launcher.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
            launcher.setVelocity(0);
            state = "1";
            double setRpm = 0;

        }

    @Override
    public void loop() {
        double tickspersec = launcher.getVelocity();
        double rpm = calculateRpm(tickspersec);
        telemetry.addData("RPM",rpm);
        //shoot(setRpm);
        if (gamepad2.a) {shoot(2400);}
        if (gamepad2.y) {shoot(2300);}
        if (gamepad2.b) {shoot(2200);}
        if (gamepad2.x) {shoot(2100);}
        if (gamepad2.dpad_right) {shoot(2000);}
        if (gamepad2.dpad_left) {shoot(1900);}
        if (gamepad2.dpad_up) {shoot(1800);}
        if (gamepad2.dpad_down) {shoot(1700);}
        if (gamepad2.right_bumper) {shoot(0);}
    }


    private void shoot(double setRpm){
            double setVelocity = calculateTicks(setRpm);
           launcher.setVelocity(setVelocity);
        double CurrentVelocity = launcher.getVelocity();
        double currentRpm = calculateRpm(CurrentVelocity);
      //  double setRpm = calculateRpm(SetVelocity);
        telemetry.addData("currentRpm",currentRpm);
        telemetry.addData("setRpm",setRpm);
        }
    private double calculateRpm (double tickspersec){
        double rpm = (tickspersec/28)*60;
        return rpm;
    }
    private double calculateTicks (double Rpm){
        double tickspersec = (Rpm*28)/60;
        return tickspersec;
    }
    }




