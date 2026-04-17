package com.tde.apiPullman.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tde.apiPullman.dto.ConfirmacionRequest;
import com.tde.apiPullman.dto.LoteResponse;
import com.tde.apiPullman.percistence.entity.EventosBoletera;
import com.tde.apiPullman.service.EventosBoleteraService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/sincronizacion/eventosBoletera")
@RequiredArgsConstructor
public class EventosBoleteraController {

    private final EventosBoleteraService eventosBoleteraService;

    @GetMapping
    public ResponseEntity<LoteResponse<EventosBoletera>> obtenerLote() {
        return ResponseEntity.ok(eventosBoleteraService.obtenerLote());
    }

    @PostMapping("/confirmar")
    public ResponseEntity<Void> confirmar(@RequestBody ConfirmacionRequest request) {
    	if (request.getLoteId() == null || request.getLoteId().trim().isEmpty()) {
	        return ResponseEntity.badRequest().build();
	    }
    	eventosBoleteraService.confirmarLote(request.getLoteId());
        return ResponseEntity.ok().build();
    }
}