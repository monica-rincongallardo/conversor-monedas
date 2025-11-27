package com.alurachallenge.conversor.modelos;

import java.time.LocalDateTime;

public class RegistroConversion {
    private final String monedaBase;
    private final String monedaTarget;
    private final double valorOriginal;
    private final double valorConvertido;
    private final LocalDateTime fechaHora;

    public RegistroConversion(String monedaBase, String monedaTarget, double valorOriginal, double valorConvertido) {
        this.monedaBase = monedaBase;
        this.monedaTarget = monedaTarget;
        this.valorOriginal = valorOriginal;
        this.valorConvertido = valorConvertido;
        this.fechaHora = LocalDateTime.now();
    }

    // proporciona un formato legible para mostrar el registro en el historial
    @Override
    public String toString() {
        return String.format("[%s] %.2f %s = %.2f %s (Fecha: %s)",
                this.fechaHora.toLocalTime(),
                this.valorOriginal,
                this.monedaBase,
                this.valorConvertido,
                this.monedaTarget,
                this.fechaHora.toLocalDate());
    }
}
