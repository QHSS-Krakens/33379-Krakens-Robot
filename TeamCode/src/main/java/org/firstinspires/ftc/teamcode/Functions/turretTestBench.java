package org.firstinspires.ftc.teamcode.Functions;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;

@TeleOp(name = "Turret")
public class turretTestBench extends OpMode {
    GoBildaPinpointDriver pinpointC;
    DcMotor flywheel;
    CRServo turretServo1, turretServo2;
    Servo hood;

    int xOffset = 10;
    int yOffset = 10;
    double hiveOpening = 58.55;

    @Override
    public void init(){
        pinpointC = hardwareMap.get(GoBildaPinpointDriver.class, "pointer");
        flywheel = hardwareMap.dcMotor.get("Shooter");

        turretServo1 = hardwareMap.get(CRServo.class, "turretServo1");
        turretServo2 = hardwareMap.get(CRServo.class, "turretServo2");

        hood = hardwareMap.get(Servo.class, "hood");
        pinpointC.setPosition(new Pose2D(DistanceUnit.INCH, 0, 0, AngleUnit.DEGREES, 0));
        //pinpoint
        configurePinpoint();

        int xOffset = 10;
        int yOffset = 10;
    }

    @Override
    public void loop(){
        // |   this tests if modules work
        // V
        if(gamepad1.b){
            turretServo1.setPower(0.2);
            turretServo2.setPower(0.2);
            flywheel.setPower(0.2);
            //hood.setPosition(1.0);
        }

        // This will reset the pinpoint
        if(gamepad2.x){
            pinpointC.setPosition(new Pose2D(DistanceUnit.INCH, 0, 0, AngleUnit.DEGREES, 0));
        }

        //forward deadwheel
        //strafe deadwheel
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
}
