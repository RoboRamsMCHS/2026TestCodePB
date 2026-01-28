// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.








// Commands for subsystems


package frc.robot.commands;

import frc.robot.subsystems.DrivetrainSubsystem;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;

public final class Autos {
  /** Example static factory for an autonomous command. */
 public static Command exampleAuto(DrivetrainSubsystem subsystem) {
    return Commands.sequence(
        Commands.run(() -> subsystem.arcadeDrive(0.2, 0.0), subsystem)
                .withTimeout(2.0),
        Commands.runOnce(() -> subsystem.arcadeDrive(0.0, 0.0), subsystem)
    );
}

  private Autos() {
    throw new UnsupportedOperationException("This is a utility class!");
  }
}
