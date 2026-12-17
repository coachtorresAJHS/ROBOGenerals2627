package org.firstinspires.ftc.teamcode.background;

import com.qualcomm.hardware.sparkfun.SparkFunOTOS;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class OTOS {
    SparkFunOTOS myOtos;
    public void init(HardwareMap hwMap){
        myOtos = hwMap.get(SparkFunOTOS.class, "sensor_otos");
        configureOtos(myOtos);

    }
    /*SparkFunOTOS.Pose2D pos = myOtos.getPosition();
    public double x = pos.x;
    public double y = pos.y;
    public double h = pos.h;*/

    private void configureOtos(SparkFunOTOS myOtos){
        myOtos.setLinearUnit(DistanceUnit.INCH);
        myOtos.setAngularUnit(AngleUnit.DEGREES);
        SparkFunOTOS.Pose2D offset = new SparkFunOTOS.Pose2D(0, 0, 0);
        myOtos.setOffset(offset);
        myOtos.setLinearScalar(1);
        myOtos.setAngularScalar(1);
        // Reset the tracking algorithm - this resets the position to the origin,
        // but can also be used to recover from some rare tracking errors
        myOtos.resetTracking();
        // calibrateImu(), you can specify the number of samples to take and whether
        // to wait until the calibration is complete. If no parameters are provided,
        // it will take 255 samples and wait until done; each sample takes about
        // 2.4ms, so about 612ms total
        myOtos.calibrateImu();
        // After resetting the tracking, the OTOS will report that the robot is at
        // the origin. If your robot does not start at the origin, or you have
        // another source of location information (eg. vision odometry), you can set
        // the OTOS location to match and it will continue to track from there.
        SparkFunOTOS.Pose2D currentPosition = new SparkFunOTOS.Pose2D(0, 0, 0);
        myOtos.setPosition(currentPosition);
    }
    public double[] getPosition (){
        SparkFunOTOS.Pose2D pos = myOtos.getPosition();
        return new double[]{-pos.x, pos.y, pos.h};
    }
    public void RESETSENSOR(){
        myOtos.resetTracking();
    }

}
