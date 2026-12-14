package org.firstinspires.ftc.teamcode.Functions;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class BallHandler {

    public DcMotor intake;
    public DcMotor transfer;
    public void init(HardwareMap hardwareMap){
        intake = hardwareMap.dcMotor.get("Intake");
        transfer = hardwareMap.dcMotor.get("transfer");
    }

    public void intakeTransfer(){
        transfer.setPower(1.0);
        intake.setPower(1.0);
    }
}
