package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.Shoot;


public class Shoot_Subsystem extends SubsystemBase {
    private static Shoot_Subsystem instance; // Singleton instance
    private SparkMax elevatorMotor; // Motor controller for the elevator
    // Mutable setpoint so POV buttons can tweak shooter speed at runtime
    private double currentSetpoint = .8;
    private static final double POV_STEP = .2; // amount to change per POV press

    /**
     * Private constructor for the ElevatorSubsystem.
     * Initializes the motor and its configuration.
     */
    public Shoot_Subsystem() {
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

    elevatorMotor = new SparkMax(Shoot.MOTOR3_MOTOR_CAN_ID, MotorType.kBrushless);
        
    }

   
    public void moveUp() {
        // use preset
        setSpeed(Shoot.Setpoints.UP);
    }

     public void movedUp() {
        setSpeed(Shoot.Setpoints.dUP);
    }


    public void moveddUp() {
        setSpeed(Shoot.Setpoints.duUP);
    }

    public void movedddUp() {
        setSpeed(Shoot.Setpoints.duuUP);
    }

    /**
     * Moves the elevator down at the predefined speed.
     */
    public void moveDown() {
        setSpeed(Shoot.Setpoints.DOWN);
    }

    /**
     * Stops the elevator motor. 
     */
    public void stop() {
        setSpeed(Shoot.Setpoints.STOP);
    }

    /** Increase shooter setpoint by a fixed step (for POV up). */
    public void increaseSetpoint() {
        currentSetpoint = clamp(currentSetpoint + POV_STEP, .80, 1.0);
        // Only update the stored setpoint; do not apply to motor until triggered
        System.out.println("Shoot_Subsystem: increased setpoint to " + currentSetpoint + " (not applied)");
    }

    /** Decrease shooter setpoint by a fixed step (for POV down). */
    public void decreaseSetpoint() {
        currentSetpoint = clamp(currentSetpoint - POV_STEP, .80, 1.0);
        // Only update the stored setpoint; do not apply to motor until triggered
        System.out.println("Shoot_Subsystem: decreased setpoint to " + currentSetpoint + " (not applied)");
    }

    /** Set the current setpoint directly. */
    public void setCurrentSetpoint(double setpoint) {
        currentSetpoint = clamp(setpoint, -1.0, 1.0);
        setSpeed(currentSetpoint);
    }

    public double getCurrentSetpoint() {
        return currentSetpoint;
    }

    private double clamp(double v, double lo, double hi) {
        return Math.max(lo, Math.min(hi, v));
    }

    /**   
     * @param speed The speed to set the motor to.
     * 
     */
    private void setSpeed(double speed) {
        System.out.println("Setting elevator speed to: " + speed);
        elevatorMotor.set(speed);
    }

    /** Start running the shooter at the currently configured setpoint. */
    public void startAtCurrentSetpoint() {
        setSpeed(currentSetpoint);
        System.out.println("Shoot_Subsystem: starting at current setpoint " + currentSetpoint);
    }

    /**
     * Returns the singleton instance of the ElevatorSubsystem.
     * 
     * @return The singleton instance.
     */
    public static Shoot_Subsystem getInstance() {
        if (instance == null) {
            instance = new Shoot_Subsystem();
        }
        return instance;
    }
} 