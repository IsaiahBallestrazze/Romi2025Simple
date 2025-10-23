package frc.robot.subsystems;

import edu.wpi.first.wpilibj.DigitalOutput;
import edu.wpi.first.wpilibj.Servo;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class OnBoardIO extends SubsystemBase {// Define all global varaibles here

  private final DigitalOutput greenled = new DigitalOutput(1);// Defines LED
  private final DigitalOutput redled = new DigitalOutput(2);
  private final DigitalOutput yellowled = new DigitalOutput(3);

  private final Servo servo = new Servo(8);// defines servo

  public OnBoardIO() {} // Component setup goes here
  

  public void setGreenLed(boolean value) {// Sets green LED, TRUE or FALSE
    greenled.set(value);
  }

  public void setRedLed(boolean value) {// Sets red LED, TRUE or FALSE
    redled.set(value);
  }

  public void setYellowLed(boolean value) {// Sets yellow LED, TRUE or FALSE
    yellowled.set(value);
  }

  public void Servo(double degrees) {// Sets servo, 0 to 180 degrees
    servo.set(degrees);
  }

  @Override
  public void periodic() {}// This method will be called once per scheduler run
  
}
