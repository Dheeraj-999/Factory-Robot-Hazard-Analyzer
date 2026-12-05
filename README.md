# UC3: Calculate Hazard Risk

This branch adds hazard risk calculation to the Factory Robot Hazard Analyzer.

## Feature

The application reads arm precision, worker density, and machinery state, then calculates the hazard risk score.

Formula:

```text
Hazard Risk = ((1.0 - armPrecision) * 15.0) + (workerDensity * machineRiskFactor)
```

Machinery risk factors:

| Machinery State | Risk Factor |
|---|---:|
| Worn | 1.3 |
| Faulty | 2.0 |
| Critical | 3.0 |

Validation is not part of this use case yet.

## Files

- `Factory-Robot-Hazard-Analyzers/src/main/java/org/example/FactoryRobotHazardAnalyzer.java`
- `Factory-Robot-Hazard-Analyzers/src/test/java/FactoryRobotHazardAnalyzerTest.java`

## Run the tests

```powershell
cd Factory-Robot-Hazard-Analyzers
mvn test
```

The tests verify risk scores for worn, faulty, and critical machinery.