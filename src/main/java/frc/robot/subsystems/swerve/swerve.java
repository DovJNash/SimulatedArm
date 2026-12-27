package frc.robot.subsystems.swerve;

import edu.wpi.first.math.kinematics.ChassisSpeeds;
import edu.wpi.first.math.kinematics.SwerveDriveKinematics;
import edu.wpi.first.math.kinematics.SwerveModuleState;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.lib.generic.hardware.motor.MotorProperties;

import static frc.robot.subsystems.swerve.swerveConstants.*;

public class swerve {

    public SwerveModuleState[] createModuleStates(ChassisSpeeds chassisSpeeds) {
        SwerveDriveKinematics chassisSpeedsToModuleStates = new SwerveDriveKinematics(
                SWERVE_MODULE_POSITIONS[0],
                SWERVE_MODULE_POSITIONS[1],
                SWERVE_MODULE_POSITIONS[2],
                SWERVE_MODULE_POSITIONS[3]
        );
        return chassisSpeedsToModuleStates.toSwerveModuleStates(chassisSpeeds);
    }

    public Command stopSwerve() {
       Commands.runOnce(() -> {
           for (swerveModule module : SWERVE_MODULES) {
               module.driveMotor.setOutput(MotorProperties.ControlMode.CURRENT, 0);
               module.steerMotor.setOutput(MotorProperties.ControlMode.CURRENT, 0);
           }
       });
    }
}
