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

    public void init(){
        m.init(hardwareMap);
        drive.init(hardwareMap);
        o.init(hardwareMap);
        //telemetry.addLine("hello");
        S.init(hardwareMap);
        state = "1";
    }
    public void loop (){
        double CurrPos[] = o.getPosition();
        double X_pos = CurrPos[0];
        double Y_pos = CurrPos[1];
        double H_pos = CurrPos[2];
        telemetry.addLine(state);
        telemetry.addData("XPos", X_pos);
        telemetry.addData("YPos", Y_pos);
        telemetry.addData("Angle", H_pos);

        switch (state){
            case "1":
                sleep(7000);
                state = "2";
                break;

            case "2":
                shoot();
                state = "3";
                break;

            case "3":
                drive.FWD(0.3);
                if (X_pos >= 48){
                    drive.stopplease();
                    state = "4";
            }
            case "4":
                drive.T_L(0.3);
                if (H_pos >= 152){
                    drive.stopplease();
                    state = "5";
                }
                break;
            case "5":
                S.S3(0.28);
                S.S4(0.57);
                state = "6";
                break;
            case "6":
                drive.FWD(0.3);
                if (Y_pos >= 143){
                    drive.stopplease();
                    state = "7";
                }
                break;
            case "7":
                drive.FWD(-0.3);
               if (X_pos >= 0.75){
                   drive.stopplease();

                   state = "8B";
            }
                break;
            case "8B":
                m.IT(0.3);
                sleep(1000);
                m.T(0.5);
                sleep(2000);
                m.T(0);
                sleep(500);
                m.IT(0);
                state = "8";
                break;
            case "8":
                drive.FWD(-0.5);
                if (Y_pos >= 46.25){
                    drive.stopplease();
                    state = "9";
                }
                break;
            case "9":
                drive.T_R(0.5);
                if (H_pos >= 180){
                    drive.stopplease();
                    state = "10";
                }
                break;
            case "10:":
                drive.D_L(0.3);
                if (X_pos >= 12){
                    drive.stopplease();
                    state = "11";
                }
                break;
            case "11":
                drive.FWD(-0.5);
                if (Y_pos >= 144){
                    drive.stopplease();
                    state = "12";
                }
                break;
            case "12":
                shoot();
                state = "13";
                break;
            case "13":
                






        }
    }
    public void shoot(){
        m.L(0.68);
        sleep(2000);
        m.T(1);
        m.IT(1);
        sleep(700);
        m.L(0);
        m.T(0);
        m.IT(0);
    }


}
