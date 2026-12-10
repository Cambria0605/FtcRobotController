package org.firstinspires.ftc.teamcode;

//import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
//import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
//import com.qualcomm.robotcore.hardware.Servo;

public class Hardware{
    // Declare OpMode members

    public DcMotorEx frontLeftMotor, backLeftMotor, frontRightMotor, backRightMotor;
    //public Servo rpscwam = null;

    // HardwareMap, which connects motors in program to real ones on the robot
    HardwareMap hwMap = null;

    // Initialize standard Hardware interfaces
    public void init(HardwareMap ahwMap) {
        // Save reference to Hardware map
        hwMap = ahwMap;

        // Define and initialize everything
        frontLeftMotor = hwMap.get(DcMotorEx.class, "frontLeftMotor");
        backLeftMotor = hwMap.get(DcMotorEx.class, "backLeftMotor");
        frontRightMotor = hwMap.get(DcMotorEx.class, "frontRightMotor");
        backRightMotor = hwMap.get(DcMotorEx.class, "backRightMotor");

        //rpscwam = hwMap.get(Servo.class, "rpscwam");

        //if they still aren't working reverse back left in teleop

        // Set direction of the motor. Set direction to REVERSE if using AndyMark motors
        //frontLeftMotor.setDirection(DcMotorEx.Direction.REVERSE);
        //backLeftMotor.setDirection(DcMotorEx.Direction.REVERSE);
        //frontRightMotor.setDirection(DcMotorEx.Direction.REVERSE);
        //backRightMotor.setDirection(DcMotorEx.Direction.REVERSE);

        // Set all motors to zero power so they start turned off
        frontLeftMotor.setPower(0);
        backLeftMotor.setPower(0);
        frontRightMotor.setPower(0);
        backRightMotor.setPower(0);

        // Turn off encoders
        frontLeftMotor.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        backLeftMotor.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        frontRightMotor.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        backRightMotor.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);

        // After stopping, the motor brakes, actively resisting any external attempts to move the motor
        frontLeftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backLeftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontRightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backRightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

    }
}