// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import com.fasterxml.jackson.annotation.JsonTypeInfo.Id;
import com.pathplanner.lib.commands.PathPlannerAuto;

import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.shuffleboard.Shuffleboard;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import edu.wpi.first.cameraserver.CameraServer;
import edu.wpi.first.cscore.UsbCamera;
import edu.wpi.first.cscore.CvSink;
import edu.wpi.first.cscore.CvSource;




/**
 * The methods in this class are called automatically corresponding to each mode, as described in
 * the TimedRobot documentation. If you change the name of this class or the package after creating
 * this project, you must also update the Main.java file in the project.
 */
public class Robot extends TimedRobot
 {
  // private UsbCamera camera;
  private Command m_autonomousCommand;
  // private final EncoderRotationCounter encoderRotationCounterElevator = new EncoderRotationCounter(3);
  // private final EncoderRotationCounter encoderRotationCounterIntake = new EncoderRotationCounter(3);
  // private final EncoderRotationCounter encoder = new EncoderRotationCounter(3);
 private final RobotContainer m_robotContainer;
 

  // camera = CameraServer.startAutomaticCapture();
    
  // Optional: Set resolution and FPS
  // camera.setResolution(640, 480);
  // camera.setFPS(30);
  // Shuffleboard.getTab("Camera").add("USB Camera", CameraServer.getServer());
  // private final Elevator Sima;
  /**
   * This function is run when the robot is first started up and should be used for any
   * initialization code.
   */ 
  public Robot() {

    
        // Instantiate our RobotContainer.  This will perform all our button bindings, and put our
    // autonomous chooser on the dashboard.
   m_robotContainer = new RobotContainer();
    // Sima = new Elevator();
    // camera = CameraServer.startAutomaticCapture();
    
    // Optional: Set resolution and FPS
   
    //  Shuffleboard.getTab("Camera").add("USB Camera", CameraServer.getServer());
  }
  public boolean flag = false;
  @Override
  public void robotInit() {
    // CameraServer.startAutomaticCapture();
    // camera = CameraServer.startAutomaticCapture();
  }

  /**
   * This function is called every 20 ms, no matter the mode. Use this for items like diagnostics
   * that you want ran during disabled, autonomous, teleoperated and test.
   *
   * <p>This runs after the mode specific periodic functions, but before LiveWindow and
   * SmartDashboard integrated updating.
   */
  @Override
  public void robotPeriodic() {
    m_robotContainer.drivebase.zeroGyro();


    // Runs the Scheduler.  This is responsible for polling buttons, adding newly-scheduled
    // commands, running already-scheduled commands, removing finished or interrupted commands,
    // and running subsystem periodic() methods.  This must be called from the robot's periodic
    // block in order for anything in the Command-based framework to work.
    CommandScheduler.getInstance().run();
  }

  /** This function is called once each time the robot enters Disabled mode. */
  @Override
  public void disabledInit() {}

  @Override
  public void disabledPeriodic() {}

  /** This autonomous runs the autonomous command selected by your {@link RobotContainer} class. */
  @Override
  public void autonomousInit() {
    // m_robotContainer.Sima.encoderRotationCounter.rotations = 0;
    m_autonomousCommand = new PathPlannerAuto("New Auto");

    // schedule the autonomous command (example)
    if (m_autonomousCommand != null) {
      m_autonomousCommand.schedule();
    }

    
  }

  /** This function is called periodically during autonomous. */
  @Override
  public void autonomousPeriodic() {}

  @Override
  public void teleopInit() {
    // This makes sure that the autonomous stops running when
    // teleop starts running. If you want the autonomous to
    // continue until interrupted by another command, remove
    // m_robotContainer.Sima.encoderRotationCounter.rotations = 0;
    // this line or comment it out.
    if (m_autonomousCommand != null) {
      m_autonomousCommand.cancel();
    }
  }

  /** This function is called p eriodically during operator control. */
  @Override
  public void teleopPeriodic() {
    System.out.println(m_robotContainer.m_Vision.getID());


    // System.out.println("Encoder Elevator Absolute Position: " + getAbsPos(encoder));
    // System.out.println("Encoder Intake Absolute Position: " + getAbsPos(encoderRotationCounterIntake));
    // System.out.println("totalRotations"+getTotalRotations(totalRotations));
    
    //EncoderRotationCounter.printDebugValues();
    
   //SmartDashboard.putNumber("TL Absolute Angle", .getAbsoluteAngle());  
  }

  @Override
  public void testInit() {
    // Cancels all running commands at the start of test mode.
    CommandScheduler.getInstance().cancelAll();
  }

  /** This function is called periodically during test mode. */
  @Override
  public void testPeriodic() {}

  /** This function is called once when the robot is first started up. */
  @Override
  public void simulationInit() {}

  /** This function is called periodically whilst in simulation. */
  @Override
  public void simulationPeriodic() {}

}
