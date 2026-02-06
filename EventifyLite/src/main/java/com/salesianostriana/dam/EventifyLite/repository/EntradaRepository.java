package com.salesianostriana.dam.EventifyLite.repository;

import com.salesianostriana.dam.EventifyLite.model.Entrada;
import com.salesianostriana.dam.EventifyLite.model.Estado;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface EntradaRepository extends JpaRepository<Entrada,Long> {


    @Query("select e from Entrada e where e.evento.id = ?1")
    Page<Entrada> findByEvento_Id(Long id, Pageable pageable);





    @Query("select e from Entrada e where e.evento.id = ?1")
    List<Entrada> buscarEntradasDeUnEvento(Long id);

    List<Entrada> findByAsistente_IdAndEstado(Long id, Estado estado);

    boolean existsByFechaCompra(LocalDate fechaCompra);
}
