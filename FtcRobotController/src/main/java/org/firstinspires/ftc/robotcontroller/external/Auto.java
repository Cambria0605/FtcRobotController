package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous(name = "first try!", group = "Hardware")
public class Auto extends LinearOpMode {
    Hardware robot = new Hardware();
    //testing again
//    private ElapsedTime runtime = new ElapsedTime();

    @Override
    public void runOpMode() {
        robot.init(hardwareMap);

        telemetry.addData("status", "ready to run");
        telemetry.update();

        waitForStart();

        robot.frontLeftMotor.setPower(0);
        robot.frontRightMotor.setPower(0);
        robot.backLeftMotor.setPower(0);
        robot.backLeftMotor.setPower(0);
        sleep(500);

        robot.frontLeftMotor.setPower(0.3);
        robot.frontRightMotor.setPower(0.3);
        robot.backLeftMotor.setPower(0.3);
        robot.backLeftMotor.setPower(0.3);
        sleep(500);

        robot.frontLeftMotor.setPower(0);
        robot.frontRightMotor.setPower(0);
        robot.backLeftMotor.setPower(0);
        robot.backLeftMotor.setPower(0);
        sleep(500);

        telemetry.addData("path", "complete");
        telemetry.update();

    }
}
