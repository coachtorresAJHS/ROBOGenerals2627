package org.firstinspires.ftc.teamcode.background;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
// 0 TO 300 DEGRESES ONLY
public class Servooo {
    private CRServo Servo1;
    private CRServo Servo2;
    private Servo Servo3;
    public Servo RSAB;
    public Servo LSAB;
    private Servo Servo6;
  //  private CRServo Servo7;
   // private CRServo Servo8;

    public void init(HardwareMap hwMap){
        Servo1 = hwMap.get(CRServo.class, "Servo1");
        Servo2 = hwMap.get(CRServo.class, "Servo2");
        Servo3 = hwMap.get(Servo.class, "Servo3");
        RSAB = hwMap.get(Servo.class, "LSAB");
        LSAB = hwMap.get(Servo.class, "RSAB");
        Servo6 = hwMap.get(Servo.class, "Servo6");
       // Servo7 = hwMap.get(CRServo.class, "Servo7");
       // Servo8 = hwMap.get(CRServo.class, "Servo8");
      //  Servo4.setDirection(Servo.Direction.REVERSE);
    }

    public void ABDown(){
        LSAB(.27); // port 2 black right postivo
        RSAB(.7);
    }
    public void ABUp(){
        LSAB(0);
        RSAB(1);
    }
    public void S1 (double pos){
        Servo1.setPower(pos);
    }
    public void S2 (double pos){
        Servo2.setPower(pos);
    }
    public void S3 (double pos){
        //Servo3.setPosition(pos);  // TEMP TEST GARRISON
        Servo3.setPosition(pos);
    }
    public void RSAB(double pos){
        //Servo4.setPosition(pos); //TEMP TEST GARRISON
        RSAB.setPosition(pos);

    }
    public void LSAB (double power){
        LSAB.setPosition(power);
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

