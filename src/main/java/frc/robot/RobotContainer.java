package frc.robot;

import frc.robot.Constants.OperatorConstants;
import frc.robot.commands.Autos;
import frc.robot.subsystems.DrivetrainSubsystem;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.RunCommand;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;

public class RobotContainer {
  // 1. Rename to m_drivetrain for clarity
  private final DrivetrainSubsystem m_drivetrain = new DrivetrainSubsystem();

  private final CommandXboxController m_driverController =
      new CommandXboxController(OperatorConstants.kDriverControllerPort);

  public RobotContainer() {
    // 2. Set the default command for the drivetrain.
    // This tells the robot: "Unless I'm doing an Auto, always run arcadeDrive using the Joysticks."
    m_drivetrain.setDefaultCommand(
        new RunCommand(
            () ->
                m_drivetrain.arcadeDrive(
                    -m_driverController.getLeftY(), // Forward/Back
                    -m_driverController.getLeftX()  // Left/Right
                ),
            m_drivetrain));

    configureBindings();
  }

  private void configureBindings() {
    // 3. Removed the Trigger and ExampleCommand references that were causing errors.
    // You can add new button bindings here later, like:
    // m_driverController.a().onTrue(new InstantCommand(() -> System.out.println("A pressed")));
  }

  public Command getAutonomousCommand() {
    // 4. Pass the correctly named drivetrain to your auto factory
    return Autos.exampleAuto(m_drivetrain);
  }
}