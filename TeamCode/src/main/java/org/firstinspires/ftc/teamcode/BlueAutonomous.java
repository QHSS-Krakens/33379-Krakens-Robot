package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.IMU;


@Autonomous(name = "Blue Auto")
public class BlueAutonomous extends LinearOpMode {
   public  DcMotor frontLeftMotor, backLeftMotor, frontRightMotor,backRightMotor, intake, intakeMotor, flyWheel, transfer;

    @Override
    public void runOpMode() throws InterruptedException {

        frontLeftMotor = hardwareMap.dcMotor.get("frontLeft");
         backLeftMotor = hardwareMap.dcMotor.get("backLeft");
         frontRightMotor = hardwareMap.dcMotor.get("frontRight");
         backRightMotor = hardwareMap.dcMotor.get("backRight");
         intake = hardwareMap.dcMotor.get("Intake");
         intakeMotor = hardwareMap.dcMotor.get("Intake");
         flyWheel = hardwareMap.dcMotor.get("Shooter");
         transfer = hardwareMap.dcMotor.get("transfer");
       // CRServo turretServo1 = hardwareMap.get(CRServo.class, "turretServo1");
        //CRServo turretServo2 = hardwareMap.get(CRServo.class, "turretServo2");

        frontLeftMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        backLeftMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        frontLeftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontRightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backLeftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backRightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        frontLeftMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        frontRightMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        backLeftMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        backRightMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        IMU imu = hardwareMap.get(IMU.class, "imu");
        // Adjust the orientation parameters to match your robot
        IMU.Parameters parameters = new IMU.Parameters(new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.UP,
                RevHubOrientationOnRobot.UsbFacingDirection.FORWARD));
        // Without this, the REV Hub's orientation is assumed to be logo up / USB forward
        imu.initialize(parameters);


        waitForStart();

        if (isStopRequested()) return;

        while (opModeIsActive()) {

        }
    }

    public void openBlueHive(){
        frontLeftMotor.setTargetPosition(inchesToTicks());
        frontRightMotor.setTargetPosition();
        backLeftMotor.setTargetPosition();
        backRightMotor.setTargetPosition();

        frontRightMotor.set
    }

    public static int inchesToTicks(double inches) {
        double circumference = Math.PI * 4.09;
        double TPR = 537.7;
        double rotations = inches / circumference;
        int ticks = (int) (rotations * TPR);
        return ticks;
//ticks per rotation = 537.7
//Diameter = 4.09 inches
// circumference = ~12.849
// write conversion code

    }


}
