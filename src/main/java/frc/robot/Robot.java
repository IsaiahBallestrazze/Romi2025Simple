package frc.robot;

import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.CommandScheduler;

public class Robot extends TimedRobot {
  private Command m_autonomousCommand;
  private final RobotContainer m_robotContainer;

  //Robot does things based on the robot state (Disabled, Teleop, Autonomous, etc)

  public Robot() {
    //instantiates robot container
    m_robotContainer = new RobotContainer();
  }

  @Override
  public void robotPeriodic() {
    CommandScheduler.getInstance().run();
  }

  @Override
  public void disabledInit() {} //runs once when entering disabled

  @Override
  public void disabledPeriodic() {} //runs continuesly after initialized during the disabled state

  @Override
  public void autonomousInit() { 
    m_autonomousCommand = m_robotContainer.getAutonomousCommand(); //selects the autonomous command
    if (m_autonomousCommand != null) m_autonomousCommand.schedule(); //scheduals the auto
  }

  @Override
  public void autonomousPeriodic() {} //called periodically during autonomous

  @Override
  public void teleopInit() { //runs once on startup of Teleop
    if (m_autonomousCommand != null) m_autonomousCommand.cancel(); //kills auto
  }

  @Override
  public void teleopPeriodic() {} //called continuesly during TeleOp


}
