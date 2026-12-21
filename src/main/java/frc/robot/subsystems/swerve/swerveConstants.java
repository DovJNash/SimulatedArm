package frc.robot.subsystems.swerve;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.kinematics.SwerveDriveKinematics;
import edu.wpi.first.math.kinematics.SwerveDriveOdometry;
import edu.wpi.first.math.kinematics.SwerveModulePosition;

import static frc.robot.subsystems.swerve.swerveModuleConstants.*;
import static frc.robot.subsystems.swerve.swerveModuleConstants.RR_STEER_ENCODER;

public class swerveConstants {
    private static final double WIDTH = 0.381,
            LENGTH = 0.381;
    protected static Translation2d[] SWERVE_MODULE_POSITIONS = {new Translation2d(WIDTH, LENGTH),
            new Translation2d(WIDTH, -LENGTH),
            new Translation2d(-WIDTH, LENGTH),
            new Translation2d(-WIDTH, -LENGTH)
    };

    protected static final SwerveModulePosition[] SWERVE_MODULE_POSITIONS_2D = {new SwerveModulePosition(0, Rotation2d.fromDegrees(0)),
            new SwerveModulePosition(0, Rotation2d.fromDegrees(0)),
            new SwerveModulePosition(0, Rotation2d.fromDegrees(0)),
            new SwerveModulePosition(0, Rotation2d.fromDegrees(0)),
    };

    private static final swerveModule FL_MODULE = new swerveModule(FL_DRIVE_MOTOR, FL_STEER_MOTOR, FL_STEER_ENCODER),
            FR_MODULE = new swerveModule(FR_DRIVE_MOTOR, FR_STEER_MOTOR, FR_STEER_ENCODER),
            RL_MODULE = new swerveModule(RL_DRIVE_MOTOR, RL_STEER_MOTOR, RL_STEER_ENCODER),
            RR_MODULE = new swerveModule(RR_DRIVE_MOTOR, RR_STEER_MOTOR, RR_STEER_ENCODER);

    protected static final swerveModule[] SWERVE_MODULES = {FL_MODULE, FR_MODULE, RL_MODULE, RR_MODULE};

    protected static final SwerveDriveKinematics SWERVE_KINEMATICS = new SwerveDriveKinematics(
            SWERVE_MODULE_POSITIONS[0],
            SWERVE_MODULE_POSITIONS[1],
            SWERVE_MODULE_POSITIONS[2],
            SWERVE_MODULE_POSITIONS[3]
    );

    protected static final SwerveDriveOdometry SWERVE_ODOMETRY = new SwerveDriveOdometry(
            SWERVE_KINEMATICS, Rotation2d.k180deg, SWERVE_MODULE_POSITIONS_2D, new Pose2d(2, 2, Rotation2d.k180deg)); //TODO: write real shit

}
