package frc.robot.subsystems.swerve;

import edu.wpi.first.math.kinematics.ChassisSpeeds;
import edu.wpi.first.math.kinematics.SwerveDriveKinematics;
import edu.wpi.first.math.kinematics.SwerveDriveOdometry;
import edu.wpi.first.math.kinematics.SwerveModuleState;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.utilities.PortsConstants;

public class swerve {
    protected static final swerveModule FL_MODULE = new swerveModule(swerveModuleConstants.FL_DRIVE_MOTOR, swerveModuleConstants.FL_STEER_MOTOR, swerveModuleConstants.FL_STEER_ENCODER);
    protected static final swerveModule FR_MODULE = new swerveModule(swerveModuleConstants.FR_DRIVE_MOTOR, swerveModuleConstants.FR_STEER_MOTOR, swerveModuleConstants.FR_STEER_ENCODER);
    protected static final swerveModule RL_MODULE = new swerveModule(swerveModuleConstants.RL_DRIVE_MOTOR, swerveModuleConstants.RL_STEER_MOTOR, swerveModuleConstants.RL_STEER_ENCODER);
    protected static final swerveModule RR_MODULE = new swerveModule(swerveModuleConstants.RR_DRIVE_MOTOR, swerveModuleConstants.RR_STEER_MOTOR, swerveModuleConstants.RR_STEER_ENCODER);

    protected static final SwerveDriveOdometry swerveOdometry = new SwerveDriveOdometry(
            new SwerveDriveKinematics(
                    swerveConstants.FL_MODULE_POSITION,
                    swerveConstants.FR_MODULE_POSITION,
                    swerveConstants.RL_MODULE_POSITION,
                    swerveConstants.RR_MODULE_POSITION
            ),
            PortsConstants.SwerveConstants.swerveGyro.getRotation2d()
    );

    public SwerveModuleState[] swerveModuleStates(ChassisSpeeds chassisSpeeds) {
        SwerveDriveKinematics chassisSpeedsToModuleStates = new SwerveDriveKinematics(
                swerveConstants.FL_MODULE_POSITION,
                swerveConstants.FR_MODULE_POSITION,
                swerveConstants.RL_MODULE_POSITION,
                swerveConstants.RR_MODULE_POSITION
        );
        return chassisSpeedsToModuleStates.toSwerveModuleStates(chassisSpeeds);
    }

    public Command stopSwerve() {
        return Commands.runOnce(() ->
        {FL_MODULE.driveMotor.stopMotor();
        FR_MODULE.driveMotor.stopMotor();
        RL_MODULE.driveMotor.stopMotor();
        RR_MODULE.driveMotor.stopMotor();}
        );
    }
}
