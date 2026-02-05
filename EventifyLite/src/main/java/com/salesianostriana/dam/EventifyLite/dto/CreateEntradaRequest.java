package com.salesianostriana.dam.EventifyLite.dto;

import com.salesianostriana.dam.EventifyLite.model.Estado;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record CreateEntradaRequest(
        LocalDate fechaCompra,
        @NotNull
        Estado estado,
        @NotNull
        Long eventoId,
        @NotNull
        Long asistenteId
) {
}
