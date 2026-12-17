package org.firstinspires.ftc.teamcode.AUTO;

import static android.os.SystemClock.sleep;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.background.Motor;
import org.firstinspires.ftc.teamcode.background.OTOS;
import org.firstinspires.ftc.teamcode.background.Robot_drive;
import org.firstinspires.ftc.teamcode.background.Servooo;
@Autonomous
public class RightCorner_title2_park_shoot_drift extends OpMode {
    Motor m = new Motor();
    Robot_drive drive = new Robot_drive();
    OTOS o = new OTOS();
    Servooo S = new Servooo();
    double start_x = 0;
    double start_y = 0;
    String state;
    double SetRPM = 0;

    public void init(){
        m.init(hardwareMap);
        drive.init(hardwareMap);
        o.init(hardwareMap);
        //telemetry.addLine("hello");
        S.init(hardwareMap);
        state = "shoot";
    }
    public void loop (){
        double CurrPos[] = o.getPosition();
        double X_pos = CurrPos[0];
        double Y_pos = CurrPos[1];
        double H_pos = CurrPos[2];
        telemetry.addData("state", state);
        telemetry.addData("XPos", X_pos);
        telemetry.addData("YPos", Y_pos);
        telemetry.addData("Angle", H_pos);
        double tickspersec = m.launcher.getVelocity();
        double rpm = calculateRpm(tickspersec);
        telemetry.addData("RPM",rpm);

        switch (state){
            case "1":
             //   sleep(7000);
                state = "2";
                telemetry.addData("state", state);
                break;

            case "2":
                shoot();
                state = "3";
                telemetry.addData("state", state);
                break;

            case "3":
                drive.FWD(0.3);
                if (Y_pos <= -15){
                    drive.stopplease();
                    state = "4";
                    telemetry.addData("state", state);
            }
                break;
            case "4":
               drive.T_L(0.3);
                if (H_pos >= 132){
                    telemetry.addData("state", state);
                    drive.stopplease();
                    state = "5";

                }
                break;
            case "5":
                S.ABDown();
                state = "6";
                telemetry.addData("state", state);
                break;
            case "6":
                drive.FWD(0.3);
                m.IT(-.3);
                sleep(4000);
                drive.stopplease();
                o.RESETSENSOR();
                state = "7";
                telemetry.addData("state", state);
                break;
            case "7":

                drive.FWD(-0.1);
               if (Y_pos >= 0.50){
                   drive.stopplease();
                   sleep(3000);
                   m.IT(0);
                   state = "9";
                   telemetry.addData("state", state);
            }
                break;

            case "8":
                drive.FWD(-0.5);
                if (Y_pos >= 4){
                    drive.stopplease();
                    state = "9";
                    telemetry.addData("state", state);
                }
                break;
            case "9":
                drive.T_L(0.5);
                if (H_pos >= 175){
                    drive.stopplease();
                    state = "10";
                    telemetry.addData("state", state);
                }
                break;
            case "10":
                S.ABUp();
                shoot();
                state = "11";
                telemetry.addData("state", state);
                break;

            case "11":

                drive.D_R(0.3);
                if (X_pos <= -19){
                    drive.stopplease();
                    state = "stop";
                    telemetry.addData("state", state);
                }
                break;
            case "12":
                drive.FWD(-0.5);
                if (Y_pos >= 144){
                    drive.stopplease();
                    state = "12";
                    telemetry.addData("state", state);
                }
                break;

            case "13":
                drive.FWD(0.3);
                if (Y_pos >= 18){
                    drive.stopplease();
                }
                state = "14";
            case "14":
                drive.T_R(0.3);
                if (H_pos >= 90){
                    drive.stopplease();
                }
                state = "15";
            case "15":
                drive.FWD(0.3);
                if (Y_pos >= 42){
                    drive.stopplease();
                    state = "shoot";
                }
                    break;
            case "shoot":
                shoot();
                sleep(15000);
                break;
        }
    }
    public void shoot(){
        LAUNCH(2100);
        sleep(2000);
        m.T(.1);
        m.IT(-.5);
        sleep(2700);
        LAUNCH(0);
        m.T(0);
        m.IT(0);
    }
    private double calculateRpm (double tickspersec){
        double rpm = (tickspersec/28)*60;
        return rpm;
    }
    private void LAUNCH(double setRpm){
        double setVelocity = calculateTicks(setRpm);
        m.launcher.setVelocity(setVelocity);
        double CurrentVelocity = m.launcher.getVelocity();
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
