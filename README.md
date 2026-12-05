# UC2: Accept Inputs

This branch implements user input collection for the Factory Robot Hazard Analyzer.

## Feature

The application asks the user for:

- Arm precision
- Worker density
- Machinery state

The entered values are then displayed back to the user.

## Example input

```text
0.5
10
Critical
```

## Files

- `Factory-Robot-Hazard-Analyzers/src/main/java/org/example/FactoryRobotHazardAnalyzer.java`
- `Factory-Robot-Hazard-Analyzers/src/test/java/FactoryRobotHazardAnalyzerTest.java`

## Run the tests

```powershell
cd Factory-Robot-Hazard-Analyzers
mvn test
```

The unit test provides simulated console input and verifies that all three values are accepted and displayed.