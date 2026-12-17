package org.firstinspires.ftc.teamcode.background;

import android.net.wifi.aware.IdentityChangedListener;
import android.util.Size;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagClusterDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;
import org.firstinspires.ftc.vision.apriltag.AprilTagSingleDetection;

import java.util.ArrayList;
import java.util.List;

public class AprilTagWebcame {
    private AprilTagProcessor aprilTagProcessor;
    private VisionPortal visionPortal;
    private List<AprilTagDetection> detectedTag = new ArrayList<>();
    private Telemetry telemetry;
    public void init (HardwareMap hwMap,Telemetry telemetry){
        this.telemetry = telemetry;

        aprilTagProcessor = new AprilTagProcessor.Builder()
                .setDrawTagID(true)
                .setDrawTagOutline(true)
                .setDrawAxes(true)
                .setDrawCubeProjection(true)
                .setOutputUnits(DistanceUnit.INCH, AngleUnit.DEGREES)
                .build();

        VisionPortal.Builder builder = new VisionPortal.Builder();
        builder.setCamera(hwMap.get(WebcamName.class, "Webcam 1"));
        builder.setCameraResolution(new Size(640,480));
        builder.addProcessor(aprilTagProcessor);
        visionPortal = builder.build();

    }

   public void displayTelemetru(){
       detectedTag = aprilTagProcessor.getDetections();

        for (AprilTagDetection detection :detectedTag){
            if (detection instanceof AprilTagSingleDetection) {
                AprilTagSingleDetection singleDet = (AprilTagSingleDetection) detection;
                telemetry.addData("singletagdetect.id",singleDet.id);
            }
         else {
           AprilTagClusterDetection clusterDet = (AprilTagClusterDetection) detection;
           telemetry.addLine(String.format("\n==== Tag Cluster (%s)", clusterDet.metadata.name));
           telemetry.addLine(String.format("Percent tags found: %d", clusterDet.percentClusterFound));
           telemetry.addLine(String.format("XYZ %6.1f %6.1f %6.1f  (inch)", detection.ftcPose.x, detection.ftcPose.y, detection.ftcPose.z));
           telemetry.addLine(String.format("PRY %6.1f %6.1f %6.1f  (deg)", detection.ftcPose.pitch, detection.ftcPose.roll, detection.ftcPose.yaw));
           telemetry.addLine(String.format("RBE %6.1f %6.1f %6.1f  (inch, deg, deg)", detection.ftcPose.range, detection.ftcPose.bearing, detection.ftcPose.elevation));
       }
     // end for() loop
        }



    }

    public void update(){
        detectedTag = aprilTagProcessor.getDetections();
    }

    /*public AprilTagDetection getTagBySpecificID(int id){
        for (AprilTagDetection detection :detectedTag){
            if (detection. ==id){
                return detection;

            }
        }
        return null;


    }*/

    //12:14 on april tag video day 1

    //day 2 12/15/2026 before coach neddely is here
    // the end of day 2 13:31
    public void stop(){
        if (visionPortal != null){
            visionPortal.close();
        }
    }



}
