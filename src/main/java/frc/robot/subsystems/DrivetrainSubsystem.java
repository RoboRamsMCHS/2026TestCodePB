package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.RelativeEncoder;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class DrivetrainSubsystem extends SubsystemBase {

    // 1. Define Motor Objects
    private final SparkMax leftFront = new SparkMax(1, MotorType.kBrushless);
    private final SparkMax leftBack = new SparkMax(2, MotorType.kBrushless);
    private final SparkMax rightFront = new SparkMax(3, MotorType.kBrushless);
    private final SparkMax rightBack = new SparkMax(4, MotorType.kBrushless);

    // 2. Define Encoders
    private final RelativeEncoder leftEncoder = leftFront.getEncoder();
    private final RelativeEncoder rightEncoder = rightFront.getEncoder();

    // 3. Differential Drive (Only needs the leaders)
    private final DifferentialDrive drive = new DifferentialDrive(leftFront, rightFront);

    public DrivetrainSubsystem() {
        // --- 2026 DECLARATIVE CONFIGURATION ---
        
        // Create a config object for the Left side
        SparkMaxConfig leftConfig = new SparkMaxConfig();
        leftConfig
            .inverted(false)
            .idleMode(SparkMaxConfig.IdleMode.kBrake)
            .smartCurrentLimit(40);
        
        // Create a config object for the Right side
        SparkMaxConfig rightConfig = new SparkMaxConfig();
        rightConfig
            .inverted(true) // Typically right side is inverted
            .idleMode(SparkMaxConfig.IdleMode.kBrake)
            .smartCurrentLimit(40);

        // Set up Followers (The 2026 way)
        // leftBack follows leftFront
        SparkMaxConfig leftBackConfig = new SparkMaxConfig();
        leftBackConfig.apply(leftConfig); // Inherit settings from leader
        leftBackConfig.follow(1); // Follow ID 1 (leftFront)

        // rightBack follows rightFront
        SparkMaxConfig rightBackConfig = new SparkMaxConfig();
        rightBackConfig.apply(rightConfig);
        rightBackConfig.follow(3); // Follow ID 3 (rightFront)

        // 4. Apply everything to the hardware
        // ResetMode.kResetSafeParameters ensures a clean state
        // PersistMode.kPersistParameters saves settings through power cycles
        leftFront.configure(leftConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        leftBack.configure(leftBackConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        rightFront.configure(rightConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        rightBack.configure(rightBackConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    }

    public void arcadeDrive(double speed, double rotation) {
        drive.arcadeDrive(speed, rotation);
    }
}