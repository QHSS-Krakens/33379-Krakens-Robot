
package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;

@TeleOp(name = "Pinpoint Test")
public class pinpointTesting extends LinearOpMode {

    @Override
    public void runOpMode() {

        GoBildaPinpointDriver pinpoint =
                hardwareMap.get(
                        GoBildaPinpointDriver.class,
                        "pinpoint"
                );

        pinpoint.resetPosAndIMU();

        telemetry.addLine("Pinpoint initialized");
        telemetry.addLine("Waiting for start...");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {

            pinpoint.update();

            Pose2D position = pinpoint.getPosition();

            telemetry.addData("X Position (in)",
                    position.getX(DistanceUnit.INCH));

            telemetry.addData("Y Position (in)",
                    position.getY(DistanceUnit.INCH));

            telemetry.addData("Heading (degrees)",
                    position.getHeading(AngleUnit.DEGREES));


            telemetry.addData("Device Status",
                    pinpoint.getDeviceStatus());

            telemetry.addData("Device ID",
                    pinpoint.getDeviceID());

            telemetry.addData("X Encoder Ticks",
                    pinpoint.getEncoderX());

            telemetry.addData("Y Encoder Ticks",
                    pinpoint.getEncoderY());

            telemetry.addData("Pinpoint Frequency",
                    pinpoint.getFrequency());

            telemetry.addData("X Raw Ticks", pinpoint.getEncoderX());
            telemetry.addData("Y Raw Ticks", pinpoint.getEncoderY());
            telemetry.addData("Loop Time (us)", pinpoint.getLoopTime());


            telemetry.update();
        }
    }
}
