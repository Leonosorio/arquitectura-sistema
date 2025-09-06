package com.ejemplo.transporte.controller;

import com.ejemplo.transporte.dto.UsoDetalleDTO;
import com.ejemplo.transporte.service.UsoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/usos")
public class UsoController {
    private final UsoService service;

    public UsoController(UsoService service) { this.service = service; }

    @GetMapping("/detalle")
    public List<UsoDetalleDTO> detalle(@RequestParam Instant ini,
                                       @RequestParam Instant fin){
        return service.listarDetalle(ini, fin);
    }
}
