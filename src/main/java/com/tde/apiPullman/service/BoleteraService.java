package com.tde.apiPullman.service;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tde.apiPullman.dto.LoteResponse;

import com.tde.apiPullman.percistence.entity.Boletera;
import com.tde.apiPullman.percistence.repo.BoleteraRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BoleteraService {

	  private final BoleteraRepository boleteraRepository;

	    private static final int LIMIT = 10;

	    // 1. Obtener lote
	    @Transactional
	    public LoteResponse<Boletera> obtenerLote() {

	        String loteId = UUID.randomUUID().toString();

	        int afectados = boleteraRepository.tomarLote(loteId, LIMIT);

	        if (afectados == 0) {
	            return new LoteResponse<>(loteId, Collections.emptyList());
	        }

	        List<Boletera> registros = boleteraRepository.findByLoteId(loteId);

	        return new LoteResponse<>(loteId, registros);
	    }

	    // 2. Confirmar lote
	    @Transactional
	    public void confirmarLote(String loteId) {
	    	boleteraRepository.confirmarLote(loteId);
	    }
	}