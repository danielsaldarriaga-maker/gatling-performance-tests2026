package com.pragma.perf.requests;

import static io.gatling.javaapi.core.CoreDsl.*;
import static io.gatling.javaapi.http.HttpDsl.*;

import io.gatling.javaapi.http.HttpRequestActionBuilder;

/** Definicion de requests contra QuickPizza. Verificar endpoints contra la documentacion vigente del SUT. */
public final class QuickPizzaRequests {

    private QuickPizzaRequests() {}

    public static HttpRequestActionBuilder home() {
        return http("Home").get("/").check(status().is(200));
    }

    public static HttpRequestActionBuilder quotes() {
        return http("Obtener quotes").get("/api/quotes").check(status().is(200));
    }
}
