package frc.robot.subsystems;

import edu.wpi.first.math.geometry.Pose3d;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.RunCommand;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

import com.ctre.phoenix6.hardware.TalonFX;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

public class Climber {
    private final TalonFX ClimberMotor;
    

    public Climber() {
        this.ClimberMotor = new TalonFX(13);
    }

    public void SetSpeed(double speed) {
        this.ClimberMotor.set(speed);
    }

    public Command SetDirection(double speed) {
        return new InstantCommand(() -> SetSpeed(speed));
    }
}
