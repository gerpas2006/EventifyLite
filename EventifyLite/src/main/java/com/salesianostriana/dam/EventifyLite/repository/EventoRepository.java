package com.salesianostriana.dam.EventifyLite.repository;

import com.salesianostriana.dam.EventifyLite.model.Evento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EventoRepository extends JpaRepository<Evento,Long> {
}
