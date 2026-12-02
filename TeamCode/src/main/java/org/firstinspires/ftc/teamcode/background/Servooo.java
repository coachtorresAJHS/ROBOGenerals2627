package org.firstinspires.ftc.teamcode.background;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
// 0 TO 300 DEGRESES ONLY
public class Servooo {
    private CRServo Servo1;
    private CRServo Servo2;
    private Servo Servo3;
    private Servo Servo4;
    private Servo Servo5;
    private Servo Servo6;
  //  private CRServo Servo7;
   // private CRServo Servo8;

    public void init(HardwareMap hwMap){
        Servo1 = hwMap.get(CRServo.class, "Servo1");
        Servo2 = hwMap.get(CRServo.class, "Servo2");
        Servo3 = hwMap.get(Servo.class, "Servo3");
        Servo4 = hwMap.get(Servo.class, "Servo4");
        Servo5 = hwMap.get(Servo.class, "Servo5");
        Servo6 = hwMap.get(Servo.class, "Servo6");
       // Servo7 = hwMap.get(CRServo.class, "Servo7");
       // Servo8 = hwMap.get(CRServo.class, "Servo8");
      //  Servo4.setDirection(Servo.Direction.REVERSE);
    }
    public void S1 (double pos){
        Servo1.setPower(pos);
    }
    public void S2 (double pos){
        Servo2.setPower(pos);
    }
    public void S3 (double pos){
        //Servo3.setPosition(pos);  // TEMP TEST GARRISON
        Servo5.setPosition(pos);
    }
    public void S4 (double pos){
        //Servo4.setPosition(pos); //TEMP TEST GARRISON
        Servo6.setPosition(pos);
    }
    public void S5 (double power){
        Servo5.setPosition(power);
    }
    public void S6 (double power){
        Servo6.setPosition(power);
    }
   /* public void S7 (double power) {
        Servo7.setPower(power);
    }
    public void S8 (double power){
        Servo8.setPower(power);
    }

    */


}

