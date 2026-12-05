# UC6: Custom Exception

This branch introduces the custom `RobotSafetyException` for invalid robot inputs.

## Feature

Validation failures now throw `RobotSafetyException` instead of returning a temporary error value.

The main method catches the exception and displays its message.

Error messages include:

- `Error: Arm precision must be 0.0-1.0`
- `Error: Worker density must be 1-20`
- `Error: Unsupported machinery state`

## Files

- `Factory-Robot-Hazard-Analyzers/src/main/java/org/example/FactoryRobotHazardAnalyzer.java`
- `Factory-Robot-Hazard-Analyzers/src/main/java/org/example/exception/RobotSafetyException.java`
- `Factory-Robot-Hazard-Analyzers/src/test/java/FactoryRobotHazardAnalyzerTest.java`
- `Factory-Robot-Hazard-Analyzers/src/test/java/exception/RobotSafetyExceptionTest.java`

## Run the tests

```powershell
cd Factory-Robot-Hazard-Analyzers
mvn test
```

The tests verify successful calculations, exception messages, and exception inheritance.