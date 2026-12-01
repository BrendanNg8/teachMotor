// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;
import frc.robot.subsystems.motorSub;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and trigger mappings) should be declared here.
 */
public class RobotContainer {
  // The robot's subsystems and commands are defined here...
  private final motorSub m_MotorSub = new motorSub(); //! STEP 6 => MEMORIZE syntax [motorSub being the file name of subsystem we made]
  private final CommandXboxController controller = new CommandXboxController(0); //! STEP 7 => MAKE CONTROLLER

  /** The container for the robot. Contains subsystems, OI devices, and commands. */
  public RobotContainer() {
    // Configure the trigger bindings
    configureBindings();
  }
  private void configureBindings() {
    controller.a().onTrue(m_MotorSub.setSpeed(0.3)); //! STEP 8 => memorize syntax: controller is the name of the controller we made, m_MotorSub we made in step 7
    controller.b().onTrue(m_MotorSub.setSpeed(0)); //! STEP 9 => memorize syntax as it's hte same in step 8 : speed is set from 0-1
  }

  public Command getAutonomousCommand() {
    return null;
  }
}
