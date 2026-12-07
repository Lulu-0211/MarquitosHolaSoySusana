package org.firstinspires.ftc.teamcode.Intake.servo;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.CRServo;
import com.seattlesolvers.solverslib.hardware.motors.CRServoEx;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;
import com.seattlesolvers.solverslib.hardware.servos.ServoExGroup;

public class IntakeServoSubsystem extends SubsystemBase {
    private CRServoEx servoLeft;
    private CRServoEx servoRight;
    public IntakeServoSubsystem(HardwareMap hwMap){
        servoLeft = new CRServoEx(hwMap, "ServoLeft");
        servoRight = new CRServoEx(hwMap, "ServoRight");

        servoRight.setInverted(true);
    }

    public void start(){
        servoLeft.set(1);
        servoRight.set(1);
    }
    public void stop(){
        servoLeft.set(0);
        servoRight.set(0);
    }
//    public double getPositionLeft(){
//        return servoLeft.getCurrentPosition();
//    }

    @Override
    public void periodic() {
        super.periodic();
    }
}