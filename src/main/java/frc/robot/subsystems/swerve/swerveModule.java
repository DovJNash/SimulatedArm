package frc.robot.subsystems.swerve;

import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.kinematics.SwerveModuleState;
import frc.lib.generic.GenericSubsystem;
import frc.lib.generic.hardware.motor.Motor;

public class swerveModule extends GenericSubsystem {

    public static SwerveModuleState state = new SwerveModuleState();
    public Motor driveMotor, steerMotor;

    public swerveModule(Motor driveMotor, Motor steerMotor) {
        this.driveMotor = driveMotor;
        this.steerMotor = steerMotor;
    }

    public static SwerveModuleState getState() {
        return state;
    }

    public static SwerveModuleState setState(Rotation2d angle, double Mps){
        state.angle = angle;
        state.speedMetersPerSecond = Mps;
        return state;
    }

    public double getCurrent(){
        return driveMotor.getCurrent();
    }

    public double rpsToRds() {
        return driveMotor.getMotorVelocity() * 2 * Math.PI;
    }
}
