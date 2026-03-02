package com.mx.global.project.service;

public interface ObsDocf01Service {
    /**
     * Guarda una nueva observación y retorna el ID (CVE_OBS) generado.
     * Si el texto es nulo o vacío, retorna 0 (estándar de ASPEL SAE).
     */
    Integer saveObservacion(String textoObservacion);
}