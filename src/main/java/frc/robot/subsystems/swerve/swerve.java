package frc.robot.subsystems.swerve;

import edu.wpi.first.math.kinematics.ChassisSpeeds;
import edu.wpi.first.math.kinematics.SwerveDriveKinematics;
import edu.wpi.first.math.kinematics.SwerveDriveOdometry;
import edu.wpi.first.math.kinematics.SwerveModuleState;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.utilities.PortsConstants;

import static frc.robot.subsystems.swerve.swerveModuleConstants.*;
import static frc.robot.subsystems.swerve.swerveConstants.*;

public class swerve {

    protected static final swerveModule[] SWERVE_MODULES = { new swerveModule(FL_DRIVE_MOTOR, FL_STEER_MOTOR, FL_STEER_ENCODER),
            new swerveModule(FR_DRIVE_MOTOR, FR_STEER_MOTOR, FR_STEER_ENCODER),
            new swerveModule(RL_DRIVE_MOTOR, RL_STEER_MOTOR, RL_STEER_ENCODER),
            new swerveModule(RR_DRIVE_MOTOR, RR_STEER_MOTOR, RR_STEER_ENCODER)};

    protected static final SwerveDriveOdometry swerveOdometry = new SwerveDriveOdometry(
            new SwerveDriveKinematics(
                    SWERVE_MODULE_POSITIONS[0],
                    SWERVE_MODULE_POSITIONS[1],
                    SWERVE_MODULE_POSITIONS[2],
                    SWERVE_MODULE_POSITIONS[3]
            ),
            //TODO: Add gyro angle here
    );

    public SwerveModuleState[] swerveModuleStates(ChassisSpeeds chassisSpeeds) {
        SwerveDriveKinematics chassisSpeedsToModuleStates = new SwerveDriveKinematics(
                SWERVE_MODULE_POSITIONS[0],
                SWERVE_MODULE_POSITIONS[1],
                SWERVE_MODULE_POSITIONS[2],
                SWERVE_MODULE_POSITIONS[3]
        );
        return chassisSpeedsToModuleStates.toSwerveModuleStates(chassisSpeeds);
    }

    public Command stopSwerve() {
        return null;
    }
}
