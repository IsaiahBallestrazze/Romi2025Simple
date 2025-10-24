// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.CommandGroups;

import frc.robot.AutoCommands.DriveDistance;
import frc.robot.AutoCommands.DriveTime;
import frc.robot.AutoCommands.TurnDegrees;
import frc.robot.AutoCommands.TurnTime;
import frc.robot.subsystems.Drivetrain;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;

public class Autonomous extends SequentialCommandGroup {
  /**
   * Creates a new Autonomous Drive based on distance. This will drive out for a specified distance,
   * turn around and drive back.
   */
  public Autonomous(Drivetrain drivetrain) {
    addCommands(
        new DriveDistance(-0.5, 10, drivetrain),
        new TurnDegrees(-0.5, 180, drivetrain),
        new DriveTime(-0.5, 10, drivetrain),
        new TurnTime(0.5, 180, drivetrain));
  }
}
