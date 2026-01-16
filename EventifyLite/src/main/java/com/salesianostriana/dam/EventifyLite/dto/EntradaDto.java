package com.salesianostriana.dam.EventifyLite.dto;

import com.salesianostriana.dam.EventifyLite.model.Asistente;
import com.salesianostriana.dam.EventifyLite.model.Estado;
import com.salesianostriana.dam.EventifyLite.model.Evento;

import java.time.LocalDate;

public record EntradaDto(
        Long id,
        LocalDate fechaCompra,
        Estado estado,
        eventoSimple evento,
        asistentemple asistente
) {
    public record eventoSimple(
            String titulo,
            LocalDate fecha
    ){}
    public record asistentemple(
            String nombre,
            String email
    ){}
}
