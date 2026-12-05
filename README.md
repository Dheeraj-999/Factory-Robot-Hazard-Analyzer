# UC8: Modular Hazard Analyzer

This branch completes the Factory Robot Hazard Analyzer with a modular, object-oriented design.

## Feature

Responsibilities are separated into dedicated classes:

- `FactoryRobotHazardAnalyzer` handles user interaction.
- `RobotHazardAuditor` coordinates validation and calculation.
- `HazardInputValidator` validates robot inputs.
- `MachineryRiskFactory` selects a risk strategy.
- `RobotHazardInput` stores the input values.
- `MachineryState` represents supported machinery states.
- `RobotSafetyException` represents validation failures.
- Risk strategies provide machinery-specific risk factors.

## Main source files

- `Factory-Robot-Hazard-Analyzers/src/main/java/org/example/FactoryRobotHazardAnalyzer.java`
- `Factory-Robot-Hazard-Analyzers/src/main/java/org/example/auditor/RobotHazardAuditor.java`
- `Factory-Robot-Hazard-Analyzers/src/main/java/org/example/enums/MachineryState.java`
- `Factory-Robot-Hazard-Analyzers/src/main/java/org/example/exception/RobotSafetyException.java`
- `Factory-Robot-Hazard-Analyzers/src/main/java/org/example/factory/MachineryRiskFactory.java`
- `Factory-Robot-Hazard-Analyzers/src/main/java/org/example/model/RobotHazardInput.java`
- `Factory-Robot-Hazard-Analyzers/src/main/java/org/example/strategy/CriticalRiskStrategy.java`
- `Factory-Robot-Hazard-Analyzers/src/main/java/org/example/strategy/FaultyRiskStrategy.java`
- `Factory-Robot-Hazard-Analyzers/src/main/java/org/example/strategy/MachineryRiskStrategy.java`
- `Factory-Robot-Hazard-Analyzers/src/main/java/org/example/strategy/WornRiskStrategy.java`
- `Factory-Robot-Hazard-Analyzers/src/main/java/org/example/validation/HazardInputValidator.java`

## Test files

Every main class has a matching test class under `Factory-Robot-Hazard-Analyzers/src/test/java`.

## Run the tests

```powershell
cd Factory-Robot-Hazard-Analyzers
mvn test
```

The full test suite covers input handling, validation, exception messages, model values, state conversion, risk strategies, the risk factory, the auditor, and non-finite input handling.