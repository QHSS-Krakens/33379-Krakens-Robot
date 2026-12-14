package org.firstinspires.ftc.teamcode;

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
        turretTestBench turret = new turretTestBench();
        BallHandler ball = new BallHandler();

        @Override
        public void init(){
            drive.init(hardwareMap);
            turret.init(hardwareMap);
        }

        @Override
        public void loop() {
            double y = -gamepad1.left_stick_y; // Remember, Y stick value is reversed
            double x = gamepad1.left_stick_x;
            double rx = gamepad1.right_stick_x;
            drive.drive(y, x, rx);
            turret.function();
            if(gamepad1.circle){

                turret.pinpointC.setPosition(new Pose2D(DistanceUnit.INCH, 0, 0, AngleUnit.DEGREES, 0));
            }

            if(gamepad1.square){
                ball.intakeTransfer();
            }
        }

        public static int ticksToInches(double ticks){
            int inches = 0;
            double circumference = Math.PI * 4.09;
            double ticksPerRevolution = 537.7;
            inches = (int) ((ticks / ticksPerRevolution) * circumference);
            return inches;

        }

}
