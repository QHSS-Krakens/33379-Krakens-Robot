package org.firstinspires.ftc.teamcode.Functions;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;
import java.util.concurrent.TimeUnit;



@TeleOp(name = "ThirdCode")
public class gm0code extends LinearOpMode {
    GoBildaPinpointDriver pinpointC;
    int xOffset = 10;
    int yOffset = 10;

    @Override
    public void runOpMode() throws InterruptedException {
        //Coordinates
        /*

        
         */


       // krakens_io krf = new krakens_io();

        // Declare our motors
        // Make sure your ID's match your configuration

        ElapsedTime elapse = new ElapsedTime();


        DcMotor frontLeftMotor = hardwareMap.dcMotor.get("frontLeft");
        DcMotor backLeftMotor = hardwareMap.dcMotor.get("backLeft");
        DcMotor frontRightMotor = hardwareMap.dcMotor.get("frontRight");
        DcMotor backRightMotor = hardwareMap.dcMotor.get("backRight");
        DcMotor intake = hardwareMap.dcMotor.get("Intake");
        //DcMotor intakeMotor = hardwareMap.dcMotor.get("Intake");
        DcMotor flyWheel = hardwareMap.dcMotor.get("Shooter");
        DcMotor transfer = hardwareMap.dcMotor.get("transfer");
        //CRServo spindexer = hardwareMap.get(CRServo.class, "spindexer");
        CRServo turretServo1 = hardwareMap.get(CRServo.class, "turretServo1");
        CRServo turretServo2 = hardwareMap.get(CRServo.class, "turretServo2");
        // Reverse the right side motors. This may be wrong for your setup.
        // If your robot moves backwards when commanded to go forwards,
        // reverse the left side instead.
        // See the note about this earlier on this page.
        frontLeftMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        backLeftMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        //breaking
        frontLeftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontRightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backLeftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backRightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        //Encoder init


        pinpointC = hardwareMap.get(GoBildaPinpointDriver.class, "pointer");


        //Servo hood = hardwareMap.get(Servo.class, "hood");
        pinpointC.setPosition(new Pose2D(DistanceUnit.INCH, 0, 0, AngleUnit.DEGREES, 0));
        //pinpoint
        configurePinpoint();
        int xOffset = 10;
        int yOffset = 10;
        System.out.println(inchesToTicks(141.5));
        System.out.println(inchesToTicks(141.5));

        // Retrieve the IMU from the hardware map

        IMU imu = hardwareMap.get(IMU.class, "imu");
        // Adjust the orientation parameters to match your robot
        IMU.Parameters parameters = new IMU.Parameters(new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.RIGHT,
                RevHubOrientationOnRobot.UsbFacingDirection.UP));
        // Without this, the REV Hub's orientation is assumed to be logo up / USB forward
        imu.initialize(parameters);

        waitForStart();

        if (isStopRequested()) return;

        while (opModeIsActive()) {
            double y = -gamepad1.left_stick_y; // Remember, Y stick value is reversed
            double x = gamepad1.left_stick_x;
            double rx = gamepad1.right_stick_x;

            // This button choice was made so that it is hard to hit on accident,
            // it can be freely changed based on preference.
            // The equivalent button is start on Xbox-style controllers.
            if (gamepad1.x) {
                imu.resetYaw();
            }

            double botHeading = imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS);

            // Rotate the movement direction counter to the bot's rotation
            double rotX = x * Math.cos(-botHeading) - y * Math.sin(-botHeading);
            double rotY = x * Math.sin(-botHeading) + y * Math.cos(-botHeading);

            rotX = rotX * 1.1;  // Counteract imperfect strafing

            // Denominator is the largest motor power (absolute value) or 1
            // This ensures all the powers maintain the same ratio,
            // but only if at least one is out of the range [-1, 1]
            double denominator = Math.max(Math.abs(rotY) + Math.abs(rotX) + Math.abs(rx), 1);
            double frontLeftPower = (rotY + rotX + rx) / denominator;
            double backLeftPower = (rotY - rotX + rx) / denominator;
            double frontRightPower = (rotY - rotX - rx) / denominator;
            double backRightPower = (rotY + rotX - rx) / denominator;

            frontLeftMotor.setPower(frontLeftPower);
            backLeftMotor.setPower(backLeftPower);
            frontRightMotor.setPower(frontRightPower);
            backRightMotor.setPower(backRightPower);



            //krf.loop();
            /*
            int currentPositionFL = frontLeftMotor.getCurrentPosition();
            int currentPositionFR = frontRightMotor.getCurrentPosition();
            int currentPositionBL = backLeftMotor.getCurrentPosition();
            int currentPositionBR = backRightMotor.getCurrentPosition();



            int currentPositionAverage = (currentPositionBL + currentPositionFR + currentPositionBR + currentPositionFL) / 4;

             */
            //intake
            /*
            if (gamepad1.circle) {

                offsetFL = frontLeftMotor.getCurrentPosition();
                offsetFR = frontRightMotor.getCurrentPosition();
                offsetBL= backLeftMotor.getCurrentPosition();
                offsetBR = backRightMotor.getCurrentPosition();


            }

             */

            // |   this tests if modules work
            // V
            if(gamepad1.circle){
                turretServo1.setPower(0.2);
                turretServo2.setPower(0.2);
                flyWheel.setPower(-0.67);
                intake.setPower(1.0);
                transfer.setPower(-1.0);

                //hood.setPosition(-0.2);
            }

            if(gamepad1.triangle){
                //turretServo1.setPower(0.2);
                //turretServo2.setPower(0.2);
                flyWheel.setPower(-0.67);
                intake.setPower(-1.0);
                transfer.setPower(1.0);

                //hood.setPosition(-0.2);
            }

            // This will reset the pinpoint
            if(gamepad2.square){
                pinpointC.setPosition(new Pose2D(DistanceUnit.INCH, 0, 0, AngleUnit.DEGREES, 0));
            }

            //forward deadwheel
            //strafe deadwheel
            pinpointC.update();
            Pose2D pose2d = pinpointC.getPosition();


            telemetry.addData("X position: ", pose2d.getX(DistanceUnit.INCH));
            telemetry.addData("Y position: ", pose2d.getY(DistanceUnit.INCH));
            telemetry.addData("Heading: ", pose2d.getHeading(AngleUnit.DEGREES));
            telemetry.addData("X position pinpoint", pinpointC.getEncoderX());
            telemetry.addData("Y position pinpoint", pinpointC.getEncoderY());

            telemetry.update();
        }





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

    public static int ticksToInches(double ticks){
        int inches = 0;
        double circumference = Math.PI * 4.09;
        double ticksPerRevolution = 537.7;
        inches = (int) ((ticks / ticksPerRevolution) * circumference);
        return inches;

    }

    //~/Library/Android/sdk/platform-tools/adb connect 192.168.43.1:5555

    public void configurePinpoint(){
        pinpointC.setOffsets(xOffset, yOffset, DistanceUnit.MM);
        pinpointC.setEncoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        pinpointC.setEncoderDirections(GoBildaPinpointDriver.EncoderDirection.FORWARD, GoBildaPinpointDriver.EncoderDirection.FORWARD);
        pinpointC.resetPosAndIMU();
    }

}
