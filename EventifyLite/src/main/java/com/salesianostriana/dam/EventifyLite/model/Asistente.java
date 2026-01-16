package com.salesianostriana.dam.EventifyLite.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Builder
@ToString
public class Asistente {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;

    private String nombre;
    @Column(unique = true)
    private String email;

    @OneToMany(fetch = FetchType.LAZY,mappedBy = "asistente")
    private List<Entrada> listEntrada = new ArrayList<>();
}
