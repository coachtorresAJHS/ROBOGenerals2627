package org.firstinspires.ftc.teamcode.AUTO;

import static android.os.SystemClock.sleep;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import static android.os.SystemClock.sleep;
import org.firstinspires.ftc.teamcode.background.Motor;
import org.firstinspires.ftc.teamcode.background.OTOS;
import org.firstinspires.ftc.teamcode.background.Robot_drive;
import org.firstinspires.ftc.teamcode.background.Servooo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
@TeleOp
public class pid_test extends OpMode {

    private static final Logger log = LoggerFactory.getLogger(pid_test.class);
    DcMotorEx launcher; //new DcMotorEx(hardwareMap)

        String state;

        @Override
        public void init() {
            //m.init(hardwareMap);
            //drive.init(hardwareMap);
            //o.init(hardwareMap);
            //telemetry.addLine("hello");
            //S.init(hardwareMap);
            launcher = hardwareMap.get(DcMotorEx.class, "launcher");
            launcher.setDirection(DcMotor.Direction.FORWARD);
            launcher.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
            launcher.setVelocity(0);




            state = "1";

        }

    @Override
    public void loop() {
        double tickspersec = launcher.getVelocity();
        double rpm = calculateRpm(tickspersec);
        double setRpm = 2100;
        telemetry.addData("RPM",rpm);
        shoot(setRpm);


    }


    private void shoot(double setRpm){
            double setVelocity = calculateTicks(setRpm);
           launcher.setVelocity(setVelocity);
        double CurrentVelocity = launcher.getVelocity();
        double currentRpm = calculateRpm(CurrentVelocity);
      //  double setRpm = calculateRpm(SetVelocity);
        telemetry.addData("currentRpm",currentRpm);
        telemetry.addData("setRpm",setRpm);
        if (currentRpm >= setRpm) {
            setVelocity = setVelocity -100;
        } else if (currentRpm < setRpm) {
            setVelocity = setVelocity +100;

        }
        launcher.setVelocity(setVelocity);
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




