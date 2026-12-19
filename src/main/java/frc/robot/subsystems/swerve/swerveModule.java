package frc.robot.subsystems.swerve;

import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.kinematics.SwerveModuleState;
import frc.lib.generic.GenericSubsystem;
import frc.lib.generic.hardware.encoder.Encoder;
import frc.lib.generic.hardware.motor.Motor;

import static frc.robot.subsystems.swerve.swerveModuleConstants.*;

public class swerveModule extends GenericSubsystem {

    public static SwerveModuleState targetState;
    public Motor driveMotor, steerMotor;
    public static Encoder swerveEncoder;

    public swerveModule(Motor driveMotor, Motor steerMotor, Encoder swerveEncoder) {
        this.driveMotor = driveMotor;
        this.steerMotor = steerMotor;
        swerveModule.swerveEncoder = swerveEncoder;
    }

    public static SwerveModuleState getTargetState() {
        return targetState;
    }

    public static void setTargetState(Rotation2d angle, double Mps){
        targetState.angle = angle;
        targetState.speedMetersPerSecond = Mps;
        targetState.optimize(getCurrentAngle());
    }

    public double getCurrent(){
        return driveMotor.getCurrent();
    }

    public double getMotorVelocity(){
        return steerMotor.getMotorVelocity();
    }

    public double rpsToMps() {
        return driveMotor.getMotorVelocity() * swerveWheelDiameter * Math.PI;
    }

    public static Rotation2d getCurrentAngle() {
        return Rotation2d.fromRotations(swerveEncoder.getEncoderPosition());
    }

}
