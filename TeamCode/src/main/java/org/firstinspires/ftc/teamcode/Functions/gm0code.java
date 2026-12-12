package org.firstinspires.ftc.teamcode.Functions;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;
import java.util.concurrent.TimeUnit;



@TeleOp(name = "ThirdCode")
public class gm0code extends LinearOpMode {

    @Override
    public void runOpMode() throws InterruptedException {
        //Coordinates
        /*

        
         */
        int position = 0;
        int inchBorder = 36;
        int tickBorder = inchesToTicks(inchBorder);
        double baseVoltage = 0.7;
        int baseTicks = 300;
        double incrementalVoltage = 0.02;
        int offsetFL = 0;
        int offsetFR = 0;
        int offsetBL = 0;
        int offsetBR = 0;

       // krakens_io krf = new krakens_io();

        // Declare our motors
        // Make sure your ID's match your configuration

        ElapsedTime elapse = new ElapsedTime();

        double secondsTime = 0;
        boolean timerOn = false;
        DcMotor frontLeftMotor = hardwareMap.dcMotor.get("frontLeft");
        DcMotor backLeftMotor = hardwareMap.dcMotor.get("backLeft");
        DcMotor frontRightMotor = hardwareMap.dcMotor.get("frontRight");
        DcMotor backRightMotor = hardwareMap.dcMotor.get("backRight");

        DcMotor intakeMotor = hardwareMap.dcMotor.get("Intake");
        DcMotor flyWheel = hardwareMap.dcMotor.get("Shooter");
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

            int currentPositionFL = frontLeftMotor.getCurrentPosition();
            int currentPositionFR = frontRightMotor.getCurrentPosition();
            int currentPositionBL = backLeftMotor.getCurrentPosition();
            int currentPositionBR = backRightMotor.getCurrentPosition();

            int currentPositionAverage = (currentPositionBL + currentPositionFR + currentPositionBR + currentPositionFL) / 4;
            //intake
            /*
            if (gamepad1.circle) {

                offsetFL = frontLeftMotor.getCurrentPosition();
                offsetFR = frontRightMotor.getCurrentPosition();
                offsetBL= backLeftMotor.getCurrentPosition();
                offsetBR = backRightMotor.getCurrentPosition();


            }

             */

            if(gamepad1.circle){
                turretServo1.setPower(0.5);
                turretServo2.setPower(0.5);
                flyWheel.setPower(1.0);
            }

            if (gamepad1.right_trigger > 0.5) {
                // spindexer.setPower(-1);
                //frontRightServo.setPower(-1);
               // frontLeftServo.setPower(1);
                intakeMotor.setPower(1);
            }
            else {
                /*
                frontRightServo.setPower(0);
                frontLeftServo.setPower(0);
                */
                intakeMotor.setPower(0);
            }
            //outtake
            if (gamepad1.right_bumper) {
                // spindexer.setPower(-1);
                /*
                frontRightServo.setPower(1);
                frontLeftServo.setPower(-1);
                */
                intakeMotor.setPower(-1);
            }
            else {
                /*
                frontRightServo.setPower(0);
                frontLeftServo.setPower(0);

                 */
                intakeMotor.setPower(0);
            }
            int negativeBorder = tickBorder * -1;

            secondsTime = elapse.seconds();
            if (gamepad1.left_trigger > 0.5) {
                if(!timerOn){
                    elapse.reset();
                    timerOn = true;
                }
                if (currentPositionAverage < negativeBorder){
                   // flyWheel.setPower(0.45);
                    if (secondsTime > 1.5) {
                        //spindexer.setPower(-1);
                    }
                }
                /*
                else{
                    //int stage =
                }
                
                 */

            }
            else{
                timerOn = false;
                //flyWheel.setPower(0);
                //spindexer.setPower(0);
                elapse.reset();
            }

            //Bordering
            int posFL = currentPositionFL - offsetFL;
            int posFR = currentPositionFR - offsetFR;
            int posBL = currentPositionBL - offsetBL;
            int posBR = currentPositionBR - offsetBR;


            telemetry.addData("front Right", posFR);
            telemetry.addData("back Right", posBR);
            telemetry.addData("front Left", posFL);
            telemetry.addData("back Left", posBL);
            telemetry.addData("flywheel", currentPositionAverage);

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

    //~/Library/Android/sdk/platform-tools/adb connect 192.168.43.1:5555

}
