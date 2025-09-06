package com.ejemplo.transporte.repository;

import com.ejemplo.transporte.domain.UsoTransaccion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.List;

public interface UsoTransaccionRepository extends JpaRepository<UsoTransaccion, Long> {
    @Query("""

        select u from UsoTransaccion u
          join fetch u.tarjeta t
          join fetch t.perfil p
          join fetch u.rota r
          join fetch u.localEquipamento l
        where u.fechaContabilizacion between :ini and :fin
    """)

    List<UsoTransaccion> findDetalleBetween(@Param("ini") Instant ini, @Param("fin") Instant fin);

}
