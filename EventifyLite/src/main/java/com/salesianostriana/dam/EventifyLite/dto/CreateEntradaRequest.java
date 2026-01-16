package com.salesianostriana.dam.EventifyLite.dto;

import com.salesianostriana.dam.EventifyLite.model.Estado;

import java.time.LocalDate;

public record CreateEntradaRequest(
        LocalDate fechaCompra,
        Estado estado,
        Long eventoId,
        Long asistenteId
) {
}
