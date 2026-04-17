package com.tde.apiPullman.percistence.repo;

import javax.transaction.Transactional;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.tde.apiPullman.percistence.entity.Avl;



@Repository
public interface AvlRepository extends JpaRepository<Avl, Long> {

    // 1. Tomar lote (marcar EN_PROCESO)
    @Modifying
    @Transactional
    @Query(value = "UPDATE tblDescargasAVL "+
        "SET estado_envio = 'EN_PROCESO', "+
            "lote_id = :loteId "+
        "WHERE id IN ( "+
            "SELECT TOP (:limit) id "+
            "FROM tblDescargasAVL "+
            "WHERE estado_envio = 'PENDIENTE' "+
            "ORDER BY id)" , nativeQuery = true)
    int tomarLote(@Param("loteId") String loteId,
                  @Param("limit") int limit);


    // 2. Obtener registros del lote
    List<Avl> findByLoteId(String loteId);


    // 3. Confirmar lote
    @Modifying
    @Transactional
    @Query("UPDATE Avl a SET a.estadoEnvio = 'CONFIRMADO' WHERE a.loteId = :loteId")
    int confirmarLote(@Param("loteId") String loteId);
}