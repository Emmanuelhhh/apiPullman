package com.tde.apiPullman.percistence.repo;

import javax.transaction.Transactional;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.tde.apiPullman.percistence.entity.Boletera;

import java.util.Optional;

@Repository
public interface BoleteraRepository extends JpaRepository<Boletera, Long> {

    @Modifying
    @Transactional
    @Query(value = "UPDATE tblDescargasBoletera "+
        "SET estado_envio = 'EN_PROCESO', "+
            "lote_id = :loteId "+
        "WHERE id_DGPRS IN ( "+
            "SELECT TOP (:limit) id_DGPRS "+
            "FROM tblDescargasBoletera "+
            "WHERE estado_envio = 'PENDIENTE' "+
            "ORDER BY id_DGPRS)", nativeQuery = true)
    int tomarLote(@Param("loteId") String loteId,
            @Param("limit") int limit);

    List<Boletera> findByLoteId(String loteId);

    @Modifying
    @Transactional
    @Query("UPDATE Boletera b SET b.estadoEnvio = 'CONFIRMADO' WHERE b.loteId = :loteId")
    int confirmarLote(@Param("loteId") String loteId);
}
