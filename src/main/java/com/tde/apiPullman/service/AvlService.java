package com.tde.apiPullman.service;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tde.apiPullman.dto.LoteResponse;
import com.tde.apiPullman.percistence.entity.Avl;
import com.tde.apiPullman.percistence.repo.AvlRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AvlService {

    private final AvlRepository avlRepository;

    private static final int LIMIT = 10;

    // 1. Obtener lote
    @Transactional
    public LoteResponse<Avl> obtenerLote() {

        String loteId = UUID.randomUUID().toString();

        int afectados = avlRepository.tomarLote(loteId, LIMIT);

        if (afectados == 0) {
            return new LoteResponse<>(loteId, Collections.emptyList());
        }

        List<Avl> registros = avlRepository.findByLoteId(loteId);

        return new LoteResponse<>(loteId, registros);
    }

    // 2. Confirmar lote
    @Transactional
    public void confirmarLote(String loteId) {
        avlRepository.confirmarLote(loteId);
    }
}