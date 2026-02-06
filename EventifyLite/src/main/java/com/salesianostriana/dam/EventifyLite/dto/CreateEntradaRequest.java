package com.salesianostriana.dam.EventifyLite.dto;

import com.salesianostriana.dam.EventifyLite.model.Estado;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record CreateEntradaRequest(
        LocalDate fechaCompra,
        @NotNull(message = "No puede ser nulo, asi que ya lo vas cambiando maquina")
        Estado estado,
        @NotNull(message = "No puede ser nulo, asi que ya lo vas cambiando maquina")
        Long eventoId,
        @NotNull(message = "No puede ser nulo, asi que ya lo vas cambiando maquina")
        Long asistenteId
) {
}
