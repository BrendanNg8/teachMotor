// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class motorSub extends SubsystemBase {
  TalonFX motor; //! STEP 1 => make motor above constructor => TalonFX is the motor type (similar to how you use integers or strings for variables, we use TalonFX for motors)
  /** Creates a new motorSub. */
  public motorSub() {
   motor = new TalonFX(5, "Drivetrain"); //! STEP 2 => add value to motor w 2 parameters: deviceId and a canBUs (memorize canBus, ignore deviceID rn)
  }

  public Command setSpeed(double speed) { //! STEP 3 => create method with Command data type with param. of speed
    return Commands.runOnce(() -> motor.set(speed), this); //! STEP 4 => memorize syntax => Afterwards, go to RobotContainer
  }
  @Override
  public void periodic() {
    // This method will be called once per scheduler run [IGNORE IF LEARNING MOTOR]
  }
}
