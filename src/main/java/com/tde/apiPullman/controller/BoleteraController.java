package com.tde.apiPullman.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tde.apiPullman.dto.ConfirmacionRequest;
import com.tde.apiPullman.dto.LoteResponse;
import com.tde.apiPullman.percistence.entity.Boletera;
import com.tde.apiPullman.service.BoleteraService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/sincronizacion/boletera")
@RequiredArgsConstructor
public class BoleteraController {

    private final BoleteraService boleteraService;

    @GetMapping
    public ResponseEntity<LoteResponse<Boletera>> obtenerLote() {
        return ResponseEntity.ok(boleteraService.obtenerLote());
    }

    @PostMapping("/confirmar")
    public ResponseEntity<Void> confirmar(@RequestBody ConfirmacionRequest request) {
    	if (request.getLoteId() == null || request.getLoteId().trim().isEmpty()) {
	        return ResponseEntity.badRequest().build();
	    }
    	boleteraService.confirmarLote(request.getLoteId());
        return ResponseEntity.ok().build();
    }
}