package org.firstinspires.ftc.teamcode.AUTO;

import static android.os.SystemClock.sleep;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.background.Motor;
import org.firstinspires.ftc.teamcode.background.OTOS;
import org.firstinspires.ftc.teamcode.background.Robot_drive;
import org.firstinspires.ftc.teamcode.background.Servooo;

@Autonomous

public class Right_corner_park extends OpMode {
    Motor m = new Motor();
    Robot_drive drive = new Robot_drive();
    OTOS o = new OTOS();
    Servooo S = new Servooo();
    double start_x = 0;
    double start_y = 0;
    String state;

    @Override
    public void init() {
        m.init(hardwareMap);
        drive.init(hardwareMap);
        o.init(hardwareMap);
        //telemetry.addLine("hello");
        S.init(hardwareMap);
        state = "1";

    }

    @Override
    public void loop() {

        double CurrPos[] = o.getPosition();
        double X_pos = CurrPos[0];
        double Y_pos = CurrPos[1];
        double H_pos = CurrPos[2];
        telemetry.addLine(state);
        telemetry.addData("XPos", X_pos);
        telemetry.addData("YPos", Y_pos);
        telemetry.addData("Angle", H_pos);

        switch (state) {
            case "1":
                drive.FWD(0.3);
                sleep(1300);
                    drive.stopplease();
                    state = "2";

                break;
            case "2":
                drive.T_L(0.3);
                if (H_pos >= 45){
                    drive.stopplease();
                    state = "3";
                }
                break;
            case "3":
                sleep(10000); // adjust based of how long it take pather to tilt
                shoot();
                state = "end";

                break;
        }

    }
    private void shoot(){
        m.L(0.68);
        sleep(200);
        m.T(1);
        m.IT(1);}

}