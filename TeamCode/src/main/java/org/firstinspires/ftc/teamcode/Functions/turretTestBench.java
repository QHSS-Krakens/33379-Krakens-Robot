package org.firstinspires.ftc.teamcode.Functions;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad2;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;


public class turretTestBench{

    public GoBildaPinpointDriver pinpointC;
    public DcMotor flywheel;
    public Servo turretServo1, turretServo2;
    //Servo hood;

    public int xOffset = 10;
    public int yOffset = 10;
    public double hiveOpening = 58.55;

    public Servo ballStopper;


    public void init(HardwareMap hardwareMap){

        pinpointC = hardwareMap.get(GoBildaPinpointDriver.class, "pointer");
        flywheel = hardwareMap.dcMotor.get("Shooter");

        turretServo1 = hardwareMap.get(Servo.class, "turretServo1");
        turretServo2 = hardwareMap.get(Servo.class, "turretServo2");
        ballStopper = hardwareMap.get(Servo.class, "ballStopper");

        //hood = hardwareMap.get(Servo.class, "hood");
        pinpointC.setPosition(new Pose2D(DistanceUnit.INCH, 0, 0, AngleUnit.DEGREES, 0));
        //pinpoint
        configurePinpoint();

        int xOffset = 10;
        int yOffset = -10;


    }



    public void function(){
        /*
        if(gamepad1.circle){
            pinpointC.setPosition(new Pose2D(DistanceUnit.INCH, 0, 0, AngleUnit.DEGREES, 0));
        }

         */

        //forward deadwheel
        //strafe deadwheel

        //distance from corner to hive: 57 inches
        //height from top mouth of hive: 57 inches
        pinpointC.update();
        Pose2D pose2d = pinpointC.getPosition();

        telemetry.addData("X position: ", pose2d.getX(DistanceUnit.INCH));
        telemetry.addData("Y position: ", pose2d.getY(DistanceUnit.INCH));
        telemetry.addData("Heading: ", pose2d.getHeading(AngleUnit.DEGREES));
    }

    public void configurePinpoint(){
        pinpointC.setOffsets(xOffset, yOffset, DistanceUnit.MM);
        pinpointC.setEncoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        pinpointC.setEncoderDirections(GoBildaPinpointDriver.EncoderDirection.FORWARD, GoBildaPinpointDriver.EncoderDirection.FORWARD);
        pinpointC.resetPosAndIMU();
    }

    public void autoTracking(){
        boolean isRed = false;
        if(gamepad1.circle){
          //  !isRed;
        }
    }
}
