package com.ejemplo.transporte.mapper;

import com.ejemplo.transporte.domain.UsoTransaccion;
import com.ejemplo.transporte.dto.UsoDTO;
import com.ejemplo.transporte.dto.UsoDetalleDTO;

public class UsoMapper {
    public static UsoDTO toDto(UsoTransaccion u){
        return new UsoDTO(
            u.getId(),
            u.getTarjeta().getId(),
            u.getRota().getId(),
            u.getLocalEquipamento().getId(),
            u.getFechaContabilizacion(),
            u.getValor()
        );
    }

    public static UsoDetalleDTO toDetalle(UsoTransaccion u){
        return new UsoDetalleDTO(
            u.getId(),
            u.getTarjeta().getId(),
            u.getRota().getNombre(),
            u.getLocalEquipamento().getNombre(),
            u.getTarjeta().getPerfil().getDescripcion(),
            u.getFechaContabilizacion(),
            u.getValor()
        );
    }
}
