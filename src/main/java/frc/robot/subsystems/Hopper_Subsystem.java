package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.Hopper;


public class Hopper_Subsystem extends SubsystemBase {
    private static Hopper_Subsystem instance; // Singleton instance
    private SparkMax elevatorMotor; // Motor controller for the elevator

    /**
     * Private constructor for the ElevatorSubsystem.
     * Initializes the motor and its configuration.
     */
    public Hopper_Subsystem() {
        init();
    }

    /**
     * Initializes the motor and its configuration.
     */
    private void init() {
        SparkMaxConfig defaultConfig = new SparkMaxConfig();
        defaultConfig
            .smartCurrentLimit(50) // Set current limit
            .idleMode(IdleMode.kBrake) // Set idle mode to brake
            .inverted(false); // Set motor direction

        elevatorMotor = new SparkMax(Hopper.MOTOR1_MOTOR_CAN_ID, MotorType.kBrushless);
        
    } 

   
    public void moveUp() {
        setSpeed(Hopper.Setpoints.UP);
    }

     public void movedUp() {
        setSpeed(Hopper.Setpoints.dUP);
    }


    public void moveddUp() {
        setSpeed(Hopper.Setpoints.duUP);
    }

    public void movedddUp() {
        setSpeed(Hopper.Setpoints.duuUP);
    }

    /**
     * Moves the elevator down at the predefined speed.
     */
    public void moveDown() {
        setSpeed(Hopper.Setpoints.DOWN);
    }

    /**
     * Stops the elevator motor. 
     */
    public void stop() {
        setSpeed(Hopper.Setpoints.STOP);
    }

    /**   
     * @param speed The speed to set the motor to.
     * 
     */
    private void setSpeed(double speed) {
        System.out.println("Setting elevator speed to: " + speed);
        elevatorMotor.set(speed);
    }

    /**
     * Returns the singleton instance of the ElevatorSubsystem.
     * 
     * @return The singleton instance.
     */
    public static Hopper_Subsystem getInstance() {
        if (instance == null) {
            instance = new Hopper_Subsystem();
        }
        return instance;
    }
}