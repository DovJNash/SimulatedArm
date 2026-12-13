package frc.robot.subsystems.swerve;

import edu.wpi.first.math.system.plant.DCMotor;
import frc.lib.generic.hardware.encoder.Encoder;
import frc.lib.generic.hardware.encoder.EncoderConfiguration;
import frc.lib.generic.hardware.encoder.EncoderFactory;
import frc.lib.generic.hardware.encoder.EncoderProperties;
import frc.lib.generic.hardware.motor.Motor;
import frc.lib.generic.hardware.motor.MotorConfiguration;
import frc.lib.generic.hardware.motor.MotorFactory;
import frc.lib.generic.hardware.motor.MotorProperties;
import frc.lib.generic.simulation.SimProperties;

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

    protected static final Motor[] SWERVE_DRIVE_MOTORS = {FL_DRIVE_MOTOR, FR_DRIVE_MOTOR, RL_DRIVE_MOTOR, RR_DRIVE_MOTOR};
    protected static final Motor[] SWERVE_STEER_MOTORS = {FL_STEER_MOTOR, FR_STEER_MOTOR, RL_STEER_MOTOR, RR_STEER_MOTOR};
    protected static final Encoder[] SWERVE_STEER_ENCODERS = {FL_STEER_ENCODER, FR_STEER_ENCODER, RL_STEER_ENCODER, RR_STEER_ENCODER};

    static {
        for (Motor driveMotor : SWERVE_DRIVE_MOTORS) {
            swerveMotorConfiguration(driveMotor);
        }
        for (Motor steerMotor : SWERVE_STEER_MOTORS) {
            swerveMotorConfiguration(steerMotor);
        }
        for (Encoder steerEncoder : SWERVE_STEER_ENCODERS) {
            swerveEncoderConfiguration(steerEncoder);
        }
    }

    protected static final double swerveWheelDiameter = 0.1016; //
    private static final double offset = 2;

    private static void  swerveMotorConfiguration(Motor motor) {
        final MotorConfiguration swerveMotorConfiguration = new MotorConfiguration();
        swerveMotorConfiguration.idleMode = MotorProperties.IdleMode.BRAKE;
        swerveMotorConfiguration.slot = new MotorProperties.Slot(1, 0, 0);

        swerveMotorConfiguration.simulationSlot = new MotorProperties.Slot(1, 0, 0, 0, 0, 0);
        swerveMotorConfiguration.simulationProperties = new SimProperties.Slot(
                SimProperties.SimulationType.SIMPLE_MOTOR,
                DCMotor.getKrakenX60(1),
                10,
                0.001
        );
        motor.configure(swerveMotorConfiguration);
    }

    public static void swerveEncoderConfiguration(Encoder encoder) {
        final EncoderConfiguration swerveEncoderConfiguration = new EncoderConfiguration();
        swerveEncoderConfiguration.offsetRotations = offset;
        swerveEncoderConfiguration.invert = false;
        swerveEncoderConfiguration.sensorRange = EncoderProperties.SensorRange.ZERO_TO_ONE;
    }
}

