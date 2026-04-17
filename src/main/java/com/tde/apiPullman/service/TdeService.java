package com.tde.apiPullman.service;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tde.apiPullman.dto.LoteResponse;
import com.tde.apiPullman.percistence.entity.Tde;

import com.tde.apiPullman.percistence.repo.TdeRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TdeService {

	  private final TdeRepository tdeRepository;

	    private static final int LIMIT = 10;

	    // 1. Obtener lote
	    @Transactional
	    public LoteResponse<Tde> obtenerLote() {

	        String loteId = UUID.randomUUID().toString();

	        int afectados = tdeRepository.tomarLote(loteId, LIMIT);

	        if (afectados == 0) {
	            return new LoteResponse<>(loteId, Collections.emptyList());
	        }

	        List<Tde> registros = tdeRepository.findByLoteId(loteId);

	        return new LoteResponse<>(loteId, registros);
	    }

	    // 2. Confirmar lote
	    @Transactional
	    public void confirmarLote(String loteId) {
	    	tdeRepository.confirmarLote(loteId);
	    }
	}