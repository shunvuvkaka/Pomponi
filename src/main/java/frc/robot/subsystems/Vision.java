package frc.robot.subsystems;

import java.util.function.BooleanSupplier;
import java.util.function.Supplier;

import edu.wpi.first.math.geometry.Pose3d;
import edu.wpi.first.math.kinematics.ChassisSpeeds;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.ConditionalCommand;
import edu.wpi.first.wpilibj2.command.RunCommand;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.LimelightHelpers;
import swervelib.SwerveInputStream;
import frc.robot.Constants.OperatorConstants;
import frc.robot.Constants;
import edu.wpi.first.wpilibj2.command.ParallelCommandGroup;

public class Vision {
    private final String limelightName;
    private final SwerveSubSystem swerve;

    // Tuning constants
    // Use a positive distance threshold (e.g., 0.25 meters)
    private static final double DISTANCE_THRESHOLD_METERS = 0.005;
    // Translation speeds are scaled
    private static final double TRANSLATION_SCALE = 1; // tune as needed
    // Yaw/rotation correction
    private static final double ROTATION_SCALE = 4.5; // tune as needed
    // Angle error threshold (radians) to start/stop rotating
    private static final double ANGLE_THRESHOLD_RADIANS = 0.03;

    public Vision(SwerveSubSystem swerve, String limelightName) {
        this.swerve = swerve;
        this.limelightName = limelightName;
        LimelightHelpers.setPipelineIndex(limelightName, 0); // AprilTag pipeline by default
        LimelightHelpers.setLEDMode_ForceOn(limelightName);
    }


    /**
     * Gets the latest AprilTag pose in the camera frame.
     * @return Pose3d of the tag in camera space, or null if not available
     */
    public Pose3d getAprilTagPose() {
        // Be defensive: may return null if no target
        return LimelightHelpers.getTargetPose3d_CameraSpace(limelightName);
    }

    public double getID()
    {
        return (LimelightHelpers.getFiducialID(this.limelightName));
    }
    /*
     * <summary>
     * gets the horizontal angle to the apriltag in relation to the camera in radians
     * </summary>
     * @return double angle in radians
     */
    public double getAngleRadians() {
        Pose3d tagPose = getAprilTagPose();
        return (Math.atan2(tagPose.getX(),tagPose.getZ()));
    }

    /*
     * <summary>
     * gets the position of the apriltag in relation to the camera in the horizontal axis
     * </summary>
     * @return double X position in meters//TO DO: check correct measurement
     */
    public double getX() {
        Pose3d tagPose = getAprilTagPose();
        return tagPose != null ? tagPose.getX() : 0.0;
    }

    /*
     * <summary>
     * gets the position of the apriltag in relation to the camera in the vertical axis
     * </summary>
     * @return double Y position in meters//TO DO: check correct measurement
     */

    public double getY() {
        Pose3d tagPose = getAprilTagPose();
        return tagPose != null ? tagPose.getY() : 0.0;
    }

    /*
     * <summary>
     * gets the position of the apriltag in relation to the camera in the forward/backward direction
     * </summary>
     * @return double Z position in meters//TO DO: check correct measurement
     */

    public double getZ() {
        Pose3d tagPose = getAprilTagPose();
        return tagPose != null ? tagPose.getZ() : 0.0;
    }

    // Distance to the tag in the plane (ignorin g height)
    public double getDistanceMeters() {
        Pose3d tagPose = getAprilTagPose();
        if (tagPose == null) return -1;
        double x = tagPose.getX();//this is wrong btw
        double y = tagPose.getY();
        return Math.hypot(x, y); // sqrt(x^2 + z^2)

    }

    /**
     * Calculates the movement needed to approach and align to the detected AprilTag.
     * Stops when the robot is within DISTANCE_THRESHOLD_METERS.
     * @return ChassisSpeeds to be applied to the swerve drive.
     */
    public ChassisSpeeds getAprilTagMovement() {
    
        Pose3d tagPose = getAprilTagPose();
        if (tagPose == null) {
            // No target detected; stop
            return new ChassisSpeeds(0, 0, 0);
        }
        
        
        // Rotation: try to align yaw to face the tag (use Z of Rotation3d as yaw)
        double yawError = getAngleRadians(); // radians
        double rotationalSpeed = 0.0;
        rotationalSpeed = -yawError * ROTATION_SCALE;

        return new ChassisSpeeds(0, 0, rotationalSpeed);
    }

    private static double clamp(double v, double min, double max) {
        return Math.max(min, Math.min(max, v));
    }

    /**
     * Moves the swerve drive toward and aligns to the detected AprilTag.
     */
    public void AlignToAprilTag() {
       getAprilTagMovement();
    }

    /**
     * Stops the swerve drive.
     */
    public void stop() {
        swerve.driveFieldOriented(new ChassisSpeeds(0, 0, 0));
    }
    /**
     * Change this to add whatever changes or updates you want to happen periodically. (20ms)
     */
    public void update() {
        
    }

    public Command AlignToAprilTag(SwerveSubSystem swerveDrive)
    {
        return new ConditionalCommand(new RunCommand(() -> {AlignToAprilTag();}, swerveDrive) , null, () -> {
            double distance = getAngleRadians();
            return Math.abs(distance) >= ANGLE_THRESHOLD_RADIANS;
        });
    }

    public ParallelCommandGroup AlignToAprilTag(Command driveAngular, Command driveDirect)
    {
        // public final Command driveDirectCommand = this.swerve.driveFieldOriented(driveDirect);
        return new ParallelCommandGroup(AlignToAprilTag(this.swerve), driveAngular, driveDirect);
    }

}