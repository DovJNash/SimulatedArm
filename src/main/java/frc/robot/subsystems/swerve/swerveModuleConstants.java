package frc.robot.subsystems.swerve;

import frc.lib.generic.hardware.encoder.Encoder;
import frc.lib.generic.hardware.encoder.EncoderFactory;
import frc.lib.generic.hardware.motor.Motor;
import frc.lib.generic.hardware.motor.MotorFactory;
import static frc.robot.utilities.PortsConstants.SwervePorts.*;

public class swerveModuleConstants {

    protected static final Motor
        FL_DRIVE_MOTOR = MotorFactory.createTalonFX("RB_DRIVE_MOTOR", FL_DRIVE_MOTOR_PORT),
        FR_DRIVE_MOTOR = MotorFactory.createTalonFX("RF_DRIVE_MOTOR", FR_DRIVE_MOTOR_PORT),
        RL_DRIVE_MOTOR = MotorFactory.createTalonFX("LF_DRIVE_MOTOR", RL_DRIVE_MOTOR_PORT),
        RR_DRIVE_MOTOR = MotorFactory.createTalonFX("RR_DRIVE_MOTOR", RR_DRIVE_MOTOR_PORT);

    protected static final Motor
        FL_STEER_MOTOR = MotorFactory.createTalonFX("FL_STEER_MOTOR", FL_STEER_MOTOR_PORT),
        FR_STEER_MOTOR = MotorFactory.createTalonFX("FR_STEER_MOTOR", FR_STEER_MOTOR_PORT),
        RL_STEER_MOTOR = MotorFactory.createTalonFX("RL_STEER_MOTOR", RL_STEER_MOTOR_PORT),
        RR_STEER_MOTOR = MotorFactory.createTalonFX("RR_STEER_MOTOR", RR_STEER_MOTOR_PORT);

    protected static final Encoder
        FL_STEER_ENCODER = EncoderFactory.createCanCoder("FL_STEER_ENCODER", FL_STEER_ENCODER_PORT),
        FR_STEER_ENCODER = EncoderFactory.createCanCoder("FR_STEER_ENCODER", FR_STEER_ENCODER_PORT),
        RL_STEER_ENCODER = EncoderFactory.createCanCoder("RL_STEER_ENCODER", RL_STEER_ENCODER_PORT),
        RR_STEER_ENCODER = EncoderFactory.createCanCoder("RR_STEER_ENCODER", RR_STEER_ENCODER_PORT);
    protected static final double swerveWheelDiameter = 0.1016; // 4 inches in meters
}

