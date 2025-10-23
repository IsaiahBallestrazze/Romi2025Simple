package frc.robot;

import edu.wpi.first.wpilibj.Joystick;
import frc.robot.commands.ArcadeDrive;
import frc.robot.CommandGroups.AutonomousDistance;
import frc.robot.CommandGroups.AutonomousTime;
import frc.robot.subsystems.Drivetrain;
import frc.robot.subsystems.OnBoardIO;

import edu.wpi.first.wpilibj2.command.Command;


// structure of the robot (including subsystems, commands, and button mappings) should be declared HERE, in RobotContainer.

public class RobotContainer {
  // The robot's subsystems and commands are defined here...
  private final Drivetrain m_drivetrain = new Drivetrain();
  private final OnBoardIO m_onboardIO = new OnBoardIO();
  
  // Assumes a gamepad plugged into channel 0
  private final Joystick m_controller = new Joystick(0);

    public RobotContainer() {
    // calls button bindings
    configureButtonBindings();
  }

  // Use this method to define your button to command mappings.
  private void configureButtonBindings() {
    
    m_drivetrain.setDefaultCommand(getArcadeDriveCommand()); //this command will run unless cancelled by another

    //PUT BUTTON BINDINGS HERE

  }

  public Command getAutonomousCommand() { //chooses autonoumous distance
    return new AutonomousDistance(m_drivetrain);
  }

  public Command getAutonomousCommandTwo() { //chooses autonoumous time, currently not in use
    return new AutonomousTime(m_drivetrain);
  }

  public Command getArcadeDriveCommand() {
    return new ArcadeDrive(m_drivetrain, () -> -m_controller.getRawAxis(1), () -> -m_controller.getRawAxis(2));
  }
}
