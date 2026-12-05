# UC7: Machinery Risk Mapping

This branch maps machinery states to risk factors using an enum.

## Feature

The `MachineryState` enum represents:

| Machinery State | Risk Factor |
|---|---:|
| Worn | 1.3 |
| Faulty | 2.0 |
| Critical | 3.0 |

Machinery states are case-sensitive. Unsupported or null values throw `RobotSafetyException`.

## Files

- `Factory-Robot-Hazard-Analyzers/src/main/java/org/example/FactoryRobotHazardAnalyzer.java`
- `Factory-Robot-Hazard-Analyzers/src/main/java/org/example/enums/MachineryState.java`
- `Factory-Robot-Hazard-Analyzers/src/main/java/org/example/exception/RobotSafetyException.java`
- `Factory-Robot-Hazard-Analyzers/src/test/java/FactoryRobotHazardAnalyzerTest.java`
- `Factory-Robot-Hazard-Analyzers/src/test/java/enums/MachineryStateTest.java`
- `Factory-Robot-Hazard-Analyzers/src/test/java/exception/RobotSafetyExceptionTest.java`

## Run the tests

```powershell
cd Factory-Robot-Hazard-Analyzers
mvn test
```

The tests verify state conversion, risk factors, case sensitivity, null handling, and hazard calculations.