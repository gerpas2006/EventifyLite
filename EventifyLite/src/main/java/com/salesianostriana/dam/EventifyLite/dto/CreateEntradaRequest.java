package com.salesianostriana.dam.EventifyLite.dto;

import com.salesianostriana.dam.EventifyLite.model.Estado;
import com.salesianostriana.dam.EventifyLite.validation.FechaPasada;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;

import java.time.LocalDate;

public record CreateEntradaRequest(
        @FechaPasada(fechaInicio = "2024-01-01", fechaFin = "2024-12-31")
        LocalDate fechaCompra,
        @NotNull(message = "No puede ser nulo, asi que ya lo vas cambiando maquina")
        Estado estado,
        @NotNull(message = "No puede ser nulo, asi que ya lo vas cambiando maquina")
        Long eventoId,
        @NotNull(message = "No puede ser nulo, asi que ya lo vas cambiando maquina")
        Long asistenteId
) {
}
