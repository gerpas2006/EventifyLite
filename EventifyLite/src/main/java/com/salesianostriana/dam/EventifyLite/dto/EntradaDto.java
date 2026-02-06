package com.salesianostriana.dam.EventifyLite.dto;

import com.salesianostriana.dam.EventifyLite.model.Asistente;
import com.salesianostriana.dam.EventifyLite.model.Entrada;
import com.salesianostriana.dam.EventifyLite.model.Estado;
import com.salesianostriana.dam.EventifyLite.model.Evento;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record EntradaDto(
        Long id,
        LocalDate fechaCompra,
        @NotBlank
        Estado estado,
        @NotEmpty(message = "No puede estar vacio")
        eventoSimple evento,
        @NotEmpty(message = "No puede estar vacio")
        asistentemple asistente
) {
    public record eventoSimple(
            @NotBlank
            String titulo,
            LocalDate fecha
    ){}
    public record asistentemple(
            @NotBlank
            String nombre,
            @Email
            String email
    ){}
}
