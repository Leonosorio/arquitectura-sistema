package com.ejemplo.transporte.service;

import com.ejemplo.transporte.dto.UsoDetalleDTO;
import com.ejemplo.transporte.mapper.UsoMapper;
import com.ejemplo.transporte.repository.UsoTransaccionRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class UsoService {
    private final UsoTransaccionRepository repo;

    public UsoService(UsoTransaccionRepository repo) {
        this.repo = repo;
    }

    public List<UsoDetalleDTO> listarDetalle(Instant ini, Instant fin){
        return repo.findDetalleBetween(ini, fin).stream()
                .map(UsoMapper::toDetalle)
                .toList();
    }
}
