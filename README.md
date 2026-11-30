# Gatling Performance Tests

Pruebas de performance con Gatling (Java + Gradle) contra QuickPizza (https://quickpizza.grafana.com).

## Requisitos
- JDK 17
- No requiere Gradle instalado: se usa `./gradlew`

## Estructura
```
src/gatling/java/com/pragma/perf/
  simulations/   Simulaciones (smoke, load, ...)
  scenarios/     Escenarios reutilizables
  requests/      Definicion de requests
  config/        Ambiente (EnvConfig) y SLAs
  utils/         Helpers
src/gatling/resources/
  data/ bodies/ environments/ logback-test.xml
```

## Ejecucion
```bash
# Smoke (1 usuario)
./gradlew gatlingRun --simulation com.pragma.perf.simulations.QuickPizzaSmokeSimulation

# Carga con rampa
USERS=10 RAMP_SECONDS=30 ./gradlew gatlingRun --simulation com.pragma.perf.simulations.QuickPizzaLoadSimulation
```
Reporte HTML: `build/reports/gatling/<simulacion>-<timestamp>/index.html`.

## Reglas
- Smoke verde antes de cualquier prueba de carga.
- No ejecutar carga contra ambientes sin acuerdo previo. QuickPizza es un servicio publico de demo: mantener la carga baja.
- Los SLAs de `config/Slas.java` son provisionales.
- Las simulaciones solo se ejecutan desde el equipo local. El workflow de GitHub Actions unicamente compila el codigo.
