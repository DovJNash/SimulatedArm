package frc.robot.subsystems.arm;

import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.system.plant.DCMotor;
import frc.lib.generic.Feedforward;
import frc.lib.generic.hardware.motor.*;
import frc.lib.generic.simulation.SimProperties;
import frc.lib.generic.visualization.mechanisms.MechanismFactory;
import frc.lib.generic.visualization.mechanisms.SingleJointedArmMechanism2d;


public class ArmConstants {
    public static final Motor ARM_MOTOR = MotorFactory.createTalonFX("Osama", 1);
    public static final SingleJointedArmMechanism2d ARM_MECHANISM = MechanismFactory.createSingleJointedArmMechanism("Arm", 2);

    static final Rotation2d MAX_ANGLE = Rotation2d.fromDegrees(720);
    static final Rotation2d MIN_ANGLE = Rotation2d.fromDegrees(-720);


    static {
        configureArmMotor();
    }

    private static void configureArmMotor() {
        final MotorConfiguration armMotorConfiguration = new MotorConfiguration();

        armMotorConfiguration.idleMode = MotorProperties.IdleMode.BRAKE;

        armMotorConfiguration.slot = new MotorProperties.Slot(0.145, 0, 0, 0.084973, 0, 0.13081, 0, Feedforward.Type.ARM);

        armMotorConfiguration.simulationSlot = new MotorProperties.Slot(5, 0, 1, 0, 0, 0);
        armMotorConfiguration.simulationProperties = new SimProperties.Slot(
                SimProperties.SimulationType.ARM,
                DCMotor.getFalcon500(1),
                1,
                0.5,
                0.01,
                Rotation2d.fromRotations(MIN_ANGLE.getRotations()),
                Rotation2d.fromRotations(MAX_ANGLE.getRotations()),
                true);

        ARM_MOTOR.configure(armMotorConfiguration);

        ARM_MOTOR.setMotorEncoderPosition(0);

        ARM_MOTOR.setupSignalUpdates(MotorSignal.POSITION);
        ARM_MOTOR.setupSignalUpdates(MotorSignal.VELOCITY);
        ARM_MOTOR.setupSignalUpdates(MotorSignal.VOLTAGE);
        ARM_MOTOR.setupSignalUpdates(MotorSignal.CURRENT);
        ARM_MOTOR.setupSignalUpdates(MotorSignal.CLOSED_LOOP_TARGET);

    }
}