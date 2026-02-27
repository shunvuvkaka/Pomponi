package frc.robot.subsystems;

import edu.wpi.first.wpilibj.Servo;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class LinearActuator extends SubsystemBase {
    // PWM port 0 - change this to the port you are using on the RoboRIO (note for the future: there are two actuators to configure)
    private final Servo m_actuator;

    public LinearActuator(int port) {
        m_actuator = new Servo(port);
        // Calibrate for Actuonix L16-R specs (1.0ms to 2.0ms)
        m_actuator.setBoundsMicroseconds(2000, 1501, 1500, 1499, 1000);
    }

    /**
     * Moves the actuator to a specific position.
     * @param setpoint 0.0 is fully retracted (0mm), 1.0 is fully extended (140mm)
     */
    public void setPosition(double setpoint) {
        m_actuator.set(setpoint);
    }

    public void stop() {
        // Servos don't have a "stop" but we can stop sending updates
        m_actuator.setDisabled();
    }
}