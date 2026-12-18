package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.ftccommon.external.OnCreateEventLoop;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.Functions.BallHandler;
import org.firstinspires.ftc.teamcode.Functions.FieldCentricCode;
import org.firstinspires.ftc.teamcode.Functions.turretTestBench;

import java.lang.reflect.Field;

@TeleOp(name = "Krakens Main")
public class Main extends OpMode {
        FieldCentricCode drive = new FieldCentricCode();
        IMU imu;
        turretTestBench turret = new turretTestBench();
        BallHandler ball = new BallHandler();

        @Override
        public void init(){
            drive.init(hardwareMap);
            turret.init(hardwareMap);
            imu = hardwareMap.get(IMU.class, "imu");
            RevHubOrientationOnRobot revHubOrientationOnRobot =
                    new RevHubOrientationOnRobot(RevHubOrientationOnRobot.LogoFacingDirection.UP,
                    RevHubOrientationOnRobot.UsbFacingDirection.FORWARD);
            imu.initialize(new IMU.Parameters(revHubOrientationOnRobot));
        }

        private void driveFieldRelative(double forward, double right, double rotate) {

            double robotAngle = imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS);
            // convert to polar
            double theta = Math.atan2(forward, right);
            double r = Math.hypot(forward, right);
            // rotate angle
            theta = AngleUnit.normalizeRadians(theta - robotAngle);

            // convert back to cartesian
            double newForward = r * Math.sin(theta);
            double newRight = r * Math.cos(theta);

            drive.drive(newForward, newRight, rotate);
        }

        @Override
        public void loop() {
            double y = -gamepad1.left_stick_y;
            double x = gamepad1.left_stick_x;
            double rx = gamepad1.right_stick_x;
            driveFieldRelative(x, y, rx);

            if(gamepad1.circle){

                turret.pinpointC.setPosition(new Pose2D(DistanceUnit.INCH, 0, 0, AngleUnit.DEGREES, 0));
            }

            if(gamepad1.square){
               // ball.intakeTransfer();
            }
            //turret.function();
        }

        public static int ticksToInches(double ticks){
            int inches = 0;
            double circumference = Math.PI * 4.09;
            double ticksPerRevolution = 537.7;
            inches = (int) ((ticks / ticksPerRevolution) * circumference);
            return inches;

        }

}
