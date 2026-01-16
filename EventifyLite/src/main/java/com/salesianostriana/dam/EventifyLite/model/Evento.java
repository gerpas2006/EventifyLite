package com.salesianostriana.dam.EventifyLite.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Builder
@ToString
public class Evento {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;

    private String titulo;
    private LocalDate fecha;
    private int aforoMaximo;
    private int entradasVendidas;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "evento")
    private List<Entrada> listEntradas = new ArrayList<>();
}
