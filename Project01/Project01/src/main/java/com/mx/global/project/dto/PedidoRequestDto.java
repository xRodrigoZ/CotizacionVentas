package com.mx.global.project.dto;

import java.util.List;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class PedidoRequestDto {

    @NotNull(message = "Los datos de la factura son obligatorios")
    private FacturaDto factura;

    @NotNull(message = "El pedido debe contener al menos una partida")
    @Size(min = 1, message = "El pedido debe contener al menos una partida")
    private List<ParFactP01Dto> partidas;

    // Getters y Setters
    public FacturaDto getFactura() {
        return factura;
    }

    public void setFactura(FacturaDto factura) {
        this.factura = factura;
    }

    public List<ParFactP01Dto> getPartidas() {
        return partidas;
    }

    public void setPartidas(List<ParFactP01Dto> partidas) {
        this.partidas = partidas;
    }
}