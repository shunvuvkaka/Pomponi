package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.PositionVoltage;
import com.ctre.phoenix6.controls.DutyCycleOut;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Intake extends SubsystemBase {

    // ID numbers - change these in Phoenix Tuner X!
    private final TalonFX sima = new TalonFX(17);
    private final TalonFX vacuum = new TalonFX(16);

    // Phoenix 6 Control Requests (reused to reduce CAN traffic)
    private final PositionVoltage hoodPositionRequest =
            new PositionVoltage(0).withSlot(0);

    private final DutyCycleOut rollerRequest =
            new DutyCycleOut(0);

    public Intake() {

        // Configure Sima (hood angle motor) for PID control
        TalonFXConfiguration simaConfig = new TalonFXConfiguration();

        // TODO: Tune these for your mechanism
        simaConfig.Slot0.kP = 0.5;
        simaConfig.Slot0.kI = 0.0;
        simaConfig.Slot0.kD = 0.0;

        // Apply configuration
        sima.getConfigurator().apply(simaConfig);
    }

    public void calibrateAngle() {
        // Zero internal motor position
        // (Better to use a CANcoder for real competition robots)
        sima.setPosition(0);
    }

    public void setHoodAngle(double targetRotations) {
        // Closed-loop position control
        sima.setControl(
                hoodPositionRequest.withPosition(targetRotations)
        );
    }

    public void startIntake(double speed) {
        // Clamp speed to safe range
        speed = Math.max(-1.0, Math.min(1.0, speed));

        vacuum.setControl(
                rollerRequest.withOutput(speed)
        );
    }

    public void stopIntake() {
        vacuum.setControl(
                rollerRequest.withOutput(0)
        );
    }
}