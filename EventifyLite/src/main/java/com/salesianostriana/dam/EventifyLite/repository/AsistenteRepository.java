package com.salesianostriana.dam.EventifyLite.repository;

import com.salesianostriana.dam.EventifyLite.model.Asistente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AsistenteRepository extends JpaRepository<Asistente,Long>{}
