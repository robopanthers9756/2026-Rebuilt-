// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import static edu.wpi.first.units.Units.*;

import com.ctre.phoenix6.swerve.SwerveModule.DriveRequestType;
import com.ctre.phoenix6.swerve.SwerveRequest;

import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.InstantCommand;
 
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.RobotModeTriggers;
import edu.wpi.first.wpilibj2.command.sysid.SysIdRoutine.Direction;


import frc.robot.subsystems.Hopper_Subsystem;
import frc.robot.subsystems.Agitator_Subsystem;
import frc.robot.subsystems.Shoot_Subsystem;
import frc.robot.generated.TunerConstants;
import frc.robot.subsystems.CommandSwerveDrivetrain;
import frc.robot.Constants.OIConstants;


public class RobotContainer {
    private double MaxSpeed = 0.35 * TunerConstants.kSpeedAt12Volts.in(MetersPerSecond); // kSpeedAt12Volts desired top speed
    private double MaxAngularRate = RotationsPerSecond.of(0.75).in(RadiansPerSecond); // 3/4 of a rotation per second max angular velocity
    private final Hopper_Subsystem hopper_Subsystem = new Hopper_Subsystem();
    private final Agitator_Subsystem agitator_Subsystem = new Agitator_Subsystem();
    private final Shoot_Subsystem shoot_Subsystem = new Shoot_Subsystem();
    

    /* Setting up bindings for necessary control of the swerve drive platform */
    private final SwerveRequest.FieldCentric drive = new SwerveRequest.FieldCentric()
            .withDeadband(MaxSpeed * 0.1).withRotationalDeadband(MaxAngularRate * 0.1) // Add a 10% deadband
            .withDriveRequestType(DriveRequestType.OpenLoopVoltage); // Use open-loop control for drive motors
    private final SwerveRequest.SwerveDriveBrake brake = new SwerveRequest.SwerveDriveBrake();
    private final SwerveRequest.PointWheelsAt point = new SwerveRequest.PointWheelsAt();

    private final Telemetry logger = new Telemetry(MaxSpeed*MaxSpeed);

    private final CommandXboxController operater = new CommandXboxController(OIConstants.JoyDriverID);
   private final CommandXboxController operator = new CommandXboxController(OIConstants.JoyOperatorID);

    public final CommandSwerveDrivetrain drivetrain = TunerConstants.createDrivetrain();

    public RobotContainer() {
        configureBindings();
    }

    private void configureBindings() {
        // Note that X is defined as forward according to WPILib convention,
        // and Y is defined as to the left according to WPILib convention.
        drivetrain.setDefaultCommand(
            // Drivetrain will execute this command periodically
            drivetrain.applyRequest(() ->
                drive.withVelocityX(-operater.getLeftY() * MaxSpeed) // Drive forward with negative Y (forward)
                    .withVelocityY(-operater.getLeftX() * MaxSpeed) // Drive left with negative X (left)
                    .withRotationalRate(-operater.getRightX() * MaxAngularRate) // Drive counterclockwise with negative X (left)
            )
        );

        // Idle while the robot is disabled. This ensures the configured
        // neutral mode is applied to the drive motors while disabled.             8------------->
        final var idle = new SwerveRequest.Idle();
        RobotModeTriggers.disabled().whileTrue(
            drivetrain.applyRequest(() -> idle).ignoringDisable(true)
        );

        operater.a().whileTrue(drivetrain.applyRequest(() -> brake));
        operater.b().whileTrue(drivetrain.applyRequest(() ->
            point.withModuleDirection(new Rotation2d(-operater.getLeftY(), -operater.getLeftX()))
        ));

        // Run SysId routines when holding back/start and X/Y.
        // Note that each routine should be run exactly once in a single log.
        operater.back().and(operater.y()).whileTrue(drivetrain.sysIdDynamic(Direction.kForward));
        operater.back().and(operater.x()).whileTrue(drivetrain.sysIdDynamic(Direction.kReverse));
        operater.start().and(operater.y()).whileTrue(drivetrain.sysIdQuasistatic(Direction.kForward));
        operater.start().and(operater.x()).whileTrue(drivetrain.sysIdQuasistatic(Direction.kReverse));




// operator - The Xbox 360 controller
// operater - The Xbox One controller ()
operator.a()
        .onTrue(new InstantCommand(() -> agitator_Subsystem.moveUp()))
        .onFalse(new InstantCommand(() -> agitator_Subsystem.stop()));

operator.b()
        .onTrue(new InstantCommand(() -> hopper_Subsystem.movedUp()))
        .onFalse(new InstantCommand(() -> hopper_Subsystem.stop()))
        .onTrue(new InstantCommand(() -> agitator_Subsystem.movedUp()))
        .onFalse(new InstantCommand(() -> agitator_Subsystem.stop()))
         .onTrue(new InstantCommand(() -> shoot_Subsystem.movedUp()))
        .onFalse(new InstantCommand(() -> shoot_Subsystem.stop()));

operater.b()
        .onTrue(new InstantCommand(() -> shoot_Subsystem.moveUp()))
        .onFalse(new InstantCommand(() -> shoot_Subsystem.stop()));
      
operator.leftTrigger()
    .onTrue(new InstantCommand(() -> shoot_Subsystem.startAtCurrentSetpoint()))
    .onFalse(new InstantCommand(() -> shoot_Subsystem.stop()));

operator.rightTrigger()
        .onTrue(new InstantCommand(() -> hopper_Subsystem.movedddUp()))
        .onFalse(new InstantCommand(() -> hopper_Subsystem.stop()))
        .onTrue(new InstantCommand(() -> agitator_Subsystem.moveUp()))
        .onFalse(new InstantCommand(() -> agitator_Subsystem.stop()));


operater.rightTrigger()
        .onTrue(new InstantCommand(() -> hopper_Subsystem.movedddUp()))
        .onFalse(new InstantCommand(() -> hopper_Subsystem.stop()));

operator.x()
        .onTrue(new InstantCommand(() -> hopper_Subsystem.moveUp()))
        .onFalse(new InstantCommand(() -> hopper_Subsystem.stop()))
        .onTrue(new InstantCommand(() -> shoot_Subsystem.moveUp()))
        .onFalse(new InstantCommand(() -> shoot_Subsystem.stop()))
        .onTrue(new InstantCommand(() -> agitator_Subsystem.moveUp()))
        .onFalse(new InstantCommand(() -> agitator_Subsystem.stop()));

 

operater.povLeft()
.onTrue(new InstantCommand(() -> shoot_Subsystem.decreaseSetpoint()));


operater.povRight()
.onTrue(new InstantCommand(() -> shoot_Subsystem.increaseSetpoint()));

        // Reset the field-centric heading on left bumper press.
        operater.leftBumper().onTrue(drivetrain.runOnce(drivetrain::seedFieldCentric));

        drivetrain.registerTelemetry(logger::telemeterize);
    }

    public Command getAutonomousCommand() {
        // Simple drive forward auton (original behavior)
        final var idle = new SwerveRequest.Idle();
        return Commands.sequence(
            // Reset our field centric heading to match the robot
            // facing away from our alliance station wall (0 deg).
            drivetrain.runOnce(() -> drivetrain.seedFieldCentric(Rotation2d.kZero)),
            // Then slowly drive forward (away from us) for 5 seconds.
            drivetrain.applyRequest(() ->
                drive.withVelocityX(0.5)
                    .withVelocityY(0)
                    .withRotationalRate(1)
            )
            .withTimeout(5.0),
            // Finally idle for the rest of auton
            drivetrain.applyRequest(() -> idle)
        );
    }
}
