# Configuracion por ambiente (B1)

Cada parametro se resuelve en este orden (el primero que exista gana):

1. Propiedad del sistema: `./gradlew gatlingRun -Dperf.users=10 ...`
2. Variable de entorno: `USERS=10 ./gradlew gatlingRun ...`
3. Archivo del ambiente: `environments/<perf.env>.properties` (por defecto `public`)
4. Valor por defecto en `config/EnvConfig.java`

Ambiente: `-Dperf.env=local` (o `PERF_ENV=local`) carga `local.properties`.

| Propiedad (-D) | Variable de entorno | Default | Uso |
|---|---|---|---|
| perf.env | PERF_ENV | public | Archivo de ambiente |
| perf.baseUrl | BASE_URL | https://quickpizza.grafana.com | SUT |
| perf.profile | PROFILE | smoke | smoke, ramp o constant |
| perf.users | USERS | 1 | Usuarios (perfil ramp) |
| perf.rampSeconds | RAMP_SECONDS | 10 | Duracion de la rampa (ramp) |
| perf.ratePerSecond | RATE_PER_SECOND | 0.5 | Usuarios nuevos por segundo (constant) |
| perf.durationSeconds | DURATION_SECONDS | 60 | Duracion (constant) |
| perf.data.users | DATA_USERS | data/users.csv | CSV de usuarios |
| perf.data.pizzaPreferences | DATA_PIZZA_PREFERENCES | data/pizza-preferences.csv | CSV de preferencias |
| perf.sla.p95Millis | SLA_P95_MILLIS | 800 | SLA p95 (ms) |
| perf.sla.maxFailedPercent | SLA_MAX_FAILED_PERCENT | 1.0 | % maximo de fallos |

Nunca versionar credenciales reales aqui.
