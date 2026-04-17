package com.tde.apiPullman.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tde.apiPullman.dto.ConfirmacionRequest;
import com.tde.apiPullman.dto.LoteResponse;
import com.tde.apiPullman.percistence.entity.Tde;
import com.tde.apiPullman.service.TdeService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/sincronizacion/tde")
@RequiredArgsConstructor
public class TdeController {

    private final TdeService tdeService;

    @GetMapping
    public ResponseEntity<LoteResponse<Tde>> obtenerLote() {
        return ResponseEntity.ok(tdeService.obtenerLote());
    }

    @PostMapping("/confirmar")
    public ResponseEntity<Void> confirmar(@RequestBody ConfirmacionRequest request) {
    	if (request.getLoteId() == null || request.getLoteId().trim().isEmpty()) {
	        return ResponseEntity.badRequest().build();
	    }
    	tdeService.confirmarLote(request.getLoteId());
        return ResponseEntity.ok().build();
    }
}