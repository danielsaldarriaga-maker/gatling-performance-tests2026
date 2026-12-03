package com.pragma.perf.config;

/**
 * SLAs de las simulaciones (B5). Valores PROVISIONALES: deben acordarse con el negocio
 * antes de usarse como criterio de aceptacion. Se pueden ajustar por ambiente con
 * -Dperf.sla.p95Millis y -Dperf.sla.maxFailedPercent (ver EnvConfig).
 */
public final class Slas {

    private Slas() {}

    public static int p95Millis() {
        return EnvConfig.slaP95Millis();
    }

    public static double maxFailedPercent() {
        return EnvConfig.slaMaxFailedPercent();
    }
}
