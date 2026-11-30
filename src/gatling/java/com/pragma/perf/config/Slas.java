package com.pragma.perf.config;

/**
 * SLAs de las simulaciones. Valores PROVISIONALES: deben acordarse con el negocio
 * antes de usarse como criterio de aceptacion.
 */
public final class Slas {

    private Slas() {}

    public static final int P95_MILLIS = 800;
    public static final double MAX_FAILED_PERCENT = 1.0;
}
