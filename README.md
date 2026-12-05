# UC5: Refactor Validation

This branch moves validation and risk calculation into a dedicated method.

## Feature

The main method collects user input and calls:

```java
calculateHazardRisk(armPrecision, workerDensity, machineryState)
```

The method validates the inputs and returns the hazard risk score. Invalid input returns `-1.0` so the caller can avoid displaying a score.

## Files

- `Factory-Robot-Hazard-Analyzers/src/main/java/org/example/FactoryRobotHazardAnalyzer.java`
- `Factory-Robot-Hazard-Analyzers/src/test/java/FactoryRobotHazardAnalyzerTest.java`

## Run the tests

```powershell
cd Factory-Robot-Hazard-Analyzers
mvn test
```

The tests call the calculation method directly and cover both valid and invalid scenarios.