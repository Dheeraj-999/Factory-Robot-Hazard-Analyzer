# UC4: Input Validation

This branch introduces input validation using conditional logic.

## Feature

The application validates the following values before calculating risk:

| Input | Valid Range |
|---|---|
| Arm Precision | 0.0 to 1.0 |
| Worker Density | 1 to 20 |
| Machinery State | Worn, Faulty, or Critical |

Invalid values produce a clear error message and stop the calculation.

## Files

- `Factory-Robot-Hazard-Analyzers/src/main/java/org/example/FactoryRobotHazardAnalyzer.java`
- `Factory-Robot-Hazard-Analyzers/src/test/java/FactoryRobotHazardAnalyzerTest.java`

## Run the tests

```powershell
cd Factory-Robot-Hazard-Analyzers
mvn test
```

The tests cover valid input, invalid arm precision, invalid worker density, unsupported machinery state, and boundary values.