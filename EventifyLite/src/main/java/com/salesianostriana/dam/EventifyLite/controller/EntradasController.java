package com.salesianostriana.dam.EventifyLite.controller;

import com.salesianostriana.dam.EventifyLite.dto.CreateEntradaRequest;
import com.salesianostriana.dam.EventifyLite.model.Entrada;
import com.salesianostriana.dam.EventifyLite.service.EntradaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.hibernate.query.Page;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RestController
public class EntradasController {

    private final EntradaService entradaService;

    @PostMapping("/entradas")
    public Entrada crearEntrada(@Valid  CreateEntradaRequest createEntradaRequest){
        return entradaService.crearEntrada(createEntradaRequest);
    }

    @PutMapping("/entradas/{id}/cancelar")
    public Entrada cancelarEntrada(@PathVariable Long id){
        return entradaService.cancelaerEntrada(id);
    }

//    @GetMapping("/eventos/{id}/entradas")
//    public Page mostrarEntrada(@PathVariable Long id){
//
//    }
}
