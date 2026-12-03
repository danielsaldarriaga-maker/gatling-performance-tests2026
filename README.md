# Gatling Performance Tests

Pruebas de performance con Gatling (Java + Gradle) contra QuickPizza (https://quickpizza.grafana.com).

## Requisitos
- JDK 17
- No requiere Gradle instalado: se usa `./gradlew`

## Estructura
```
src/gatling/java/com/pragma/perf/
  simulations/   Una simulacion por flujo (Browse, PizzaRating)
  scenarios/     Flujos de usuario (combinan requests)
  requests/      Peticiones reutilizables con sus checks
  config/        EnvConfig (configuracion), Slas, SimulationSupport (perfil y assertions)
  utils/         Helpers
src/gatling/resources/
  data/          CSV de datos de prueba (feeders)
  bodies/        Plantillas JSON de los requests
  environments/  Archivos de ambiente (public, local) y tabla de parametros
  logback-test.xml
```

## Flujos
| Simulacion | Flujo |
|---|---|
| `QuickPizzaBrowseSimulation` | Home y quotes (publico) |
| `QuickPizzaPizzaRatingSimulation` | Login, generar pizza y calificarla (autenticado) |

## Ejecucion
```bash
# Smoke (1 usuario, perfil por defecto)
./gradlew gatlingRun --simulation com.pragma.perf.simulations.QuickPizzaPizzaRatingSimulation

# Rampa: 10 usuarios en 30 s
./gradlew gatlingRun --simulation com.pragma.perf.simulations.QuickPizzaBrowseSimulation \
  -Dperf.profile=ramp -Dperf.users=10 -Dperf.rampSeconds=30

# Carga constante 5 minutos (0.2 usuarios nuevos por segundo)
./gradlew gatlingRun --simulation com.pragma.perf.simulations.QuickPizzaPizzaRatingSimulation \
  -Dperf.profile=constant -Dperf.ratePerSecond=0.2 -Dperf.durationSeconds=300

# Contra QuickPizza local (docker run --rm -p 3333:3333 ghcr.io/grafana/quickpizza-local:latest)
./gradlew gatlingRun --simulation com.pragma.perf.simulations.QuickPizzaPizzaRatingSimulation -Dperf.env=local
```
Reporte HTML: `build/reports/gatling/<simulacion>-<timestamp>/index.html`.

## Configuracion (B1)
URL, usuarios, duracion, perfil, archivos de datos y SLAs se cambian por `-Dperf.*`, variable de entorno o archivo de ambiente, sin tocar codigo. La tabla completa esta en `src/gatling/resources/environments/README.md`.

## Datos de prueba (B3)
Los datos salen de `src/gatling/resources/data/*.csv` y las plantillas de `bodies/`. En QuickPizza publico solo funciona el usuario `default` (`users.csv`). `users-local.csv` aplica al QuickPizza local (usuarios `user1..user5`, tomados del repo oficial de QuickPizza; sin verificar localmente).

## Correlacion y validaciones (B4, B5)
- El token del login y el id de la pizza se extraen con `check(...).saveAs(...)` y se reutilizan en las peticiones siguientes.
- Cada peticion valida su respuesta. La simulacion falla (codigo de salida distinto de cero) si el p95 supera `perf.sla.p95Millis` o los fallos superan `perf.sla.maxFailedPercent`.

## Reglas
- Smoke verde antes de cualquier prueba de carga.
- No ejecutar carga contra ambientes sin acuerdo previo. QuickPizza es un servicio publico de demo: mantener la carga baja.
- Los SLAs (p95 800 ms, 1 % de fallos) son provisionales.
- Las simulaciones solo se ejecutan desde el equipo local. El workflow de GitHub Actions unicamente compila el codigo.
