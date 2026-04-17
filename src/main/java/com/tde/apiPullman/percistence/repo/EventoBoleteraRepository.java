package com.tde.apiPullman.percistence.repo;

import java.util.List;
import java.util.Optional;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.tde.apiPullman.percistence.entity.EventosBoletera;

@Repository
public interface EventoBoleteraRepository extends JpaRepository<EventosBoletera, Long> {

    @Modifying
    @Transactional
    @Query(value = "UPDATE tblEventosBoletera "+
        "SET estado_envio = 'EN_PROCESO', "+
            "lote_id = :loteId "+
        "WHERE id_DGPRS IN ( "+
            "SELECT TOP (:limit) id_DGPRS "+
            "FROM tblEventosBoletera "+
            "WHERE estado_envio = 'PENDIENTE' "+
            "ORDER BY id_DGPRS)"
        	, nativeQuery = true)
    int tomarLote(@Param("loteId") String loteId,
            @Param("limit") int limit);

    List<EventosBoletera> findByLoteId(String loteId);

    @Modifying
    @Transactional
    @Query("UPDATE EventosBoletera e SET e.estadoEnvio = 'CONFIRMADO' WHERE e.loteId = :loteId")
    int confirmarLote(@Param("loteId") String loteId);
}