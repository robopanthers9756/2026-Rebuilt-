package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.Agitator;

public class Agitator_Subsystem extends SubsystemBase {
    private static Agitator_Subsystem instance; // Singleton instance
    private SparkMax elevatorMotor; // Motor controller for the elevator

    /**
     * Private constructor for the ElevatorSubsystem.
     * Initializes the motor and its configuration.
     */
    public Agitator_Subsystem() {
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

        elevatorMotor = new SparkMax(Agitator.MOTOR2_MOTOR_CAN_ID, MotorType.kBrushless);
        
    }

    /**
     * Moves the elevator up at the predefined speed.
     */
    public void moveUp() {
        setSpeed(Agitator.Setpoints.UP);
    }
    public void movedUp() {
        setSpeed(Agitator.Setpoints.dUP);
    }

    public void moveddUp() {
        setSpeed(Agitator.Setpoints.duUP);
    }
    public void movedddUp() {
        setSpeed(Agitator.Setpoints.duuUP);
    }


    /**
     * Moves the elevator down at the predefined speed.
     */
    public void moveDown() {
        setSpeed(Agitator.Setpoints.DOWN);
    }

    /**
     * Stops the elevator motor. 
     */
    public void stop() {
        setSpeed(Agitator.Setpoints.STOP);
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
    public static Agitator_Subsystem getInstance() {
        if (instance == null) {
            instance = new Agitator_Subsystem();
        }
        return instance;
    }
}