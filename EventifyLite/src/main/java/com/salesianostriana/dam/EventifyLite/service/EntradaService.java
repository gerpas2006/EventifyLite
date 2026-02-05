package com.salesianostriana.dam.EventifyLite.service;

import com.salesianostriana.dam.EventifyLite.dto.CreateEntradaRequest;
import com.salesianostriana.dam.EventifyLite.model.Asistente;
import com.salesianostriana.dam.EventifyLite.model.Entrada;
import com.salesianostriana.dam.EventifyLite.model.Estado;
import com.salesianostriana.dam.EventifyLite.model.Evento;
import com.salesianostriana.dam.EventifyLite.repository.AsistenteRepository;
import com.salesianostriana.dam.EventifyLite.repository.EntradaRepository;
import com.salesianostriana.dam.EventifyLite.repository.EventoRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;


@Service
@RequiredArgsConstructor
public class EntradaService {

    private final EntradaRepository entradaRepository;
    private final EventoRepository eventoRepository;
    private final AsistenteRepository asistenteRepository;


    public Entrada crearEntrada(CreateEntradaRequest createEntradaRequest){
        Evento e = eventoRepository.findById(createEntradaRequest.eventoId())
                .orElseThrow(() -> new EntityNotFoundException("No se ha encontrado el evento"));
        Asistente a = asistenteRepository.findById(createEntradaRequest.asistenteId())
                .orElseThrow(()->new EntityNotFoundException("No se han encontrado a los asistente"));

        if (createEntradaRequest.asistenteId()>e.getAforoMaximo()){
            throw new RuntimeException("No se pueden vender más entradas que aforo");
        }

        Entrada entrada = toEntity(createEntradaRequest,e,a);
        entrada.setEstado(Estado.ACTIVA);

        return entradaRepository.save(entrada);
    }

    public Entrada cancelaerEntrada(Long entradaId){
        Entrada entradaBuscada = entradaRepository.findById(entradaId)
                .orElseThrow(()-> new EntityNotFoundException("No se ha encontrado la entrada"));

        entradaBuscada.setEstado(Estado.CANCELADA);
        entradaRepository.deleteById(entradaId);
        return entradaBuscada;
    }

    public Page<Entrada> listarEntrada(Pageable pageable, Long id){
        return entradaRepository.findByEvento_Id(id, pageable);
    }


    public Entrada toEntity(CreateEntradaRequest createEntradaRequest, Evento e, Asistente a){
        return Entrada.builder()
                .fechaCompra(createEntradaRequest.fechaCompra())
                .estado(createEntradaRequest.estado())
                .evento(e)
                .asistente(a)
                .build();
    }

}
