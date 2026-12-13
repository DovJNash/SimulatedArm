package frc.robot.subsystems.swerve;

import edu.wpi.first.math.geometry.Translation2d;

public class swerveConstants {
    protected static final double FL_MODULE_POSITION_X = 0.381,
        FL_MODULE_POSITION_Y = 0.381,
        FR_MODULE_POSITION_X = 0.381,
        FR_MODULE_POSITION_Y = -0.381,
        RL_MODULE_POSITION_X = -0.381,
        RL_MODULE_POSITION_Y = 0.381,
        RR_MODULE_POSITION_X = -0.381,
        RR_MODULE_POSITION_Y = -0.381;

    protected static Translation2d FL_MODULE_POSITION = new Translation2d(FL_MODULE_POSITION_X, FL_MODULE_POSITION_Y);
    protected static Translation2d FR_MODULE_POSITION = new Translation2d(FR_MODULE_POSITION_X, FR_MODULE_POSITION_Y);
    protected static Translation2d RL_MODULE_POSITION = new Translation2d(RL_MODULE_POSITION_X, RL_MODULE_POSITION_Y);
    protected static Translation2d RR_MODULE_POSITION = new Translation2d(RR_MODULE_POSITION_X, RR_MODULE_POSITION_Y);

}
