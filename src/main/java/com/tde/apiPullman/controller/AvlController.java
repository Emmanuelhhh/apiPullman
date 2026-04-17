package com.tde.apiPullman.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tde.apiPullman.dto.ConfirmacionRequest;
import com.tde.apiPullman.dto.LoteResponse;
import com.tde.apiPullman.percistence.entity.Avl;
import com.tde.apiPullman.service.AvlService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/sincronizacion/avl")
@RequiredArgsConstructor
public class AvlController {

    private final AvlService avlService;

    @GetMapping
    public ResponseEntity<LoteResponse<Avl>> obtenerLote() {
        return ResponseEntity.ok(avlService.obtenerLote());
    }

    @PostMapping("/confirmar")
    public ResponseEntity<Void> confirmar(@RequestBody ConfirmacionRequest request) {
       
    	 if (request.getLoteId() == null || request.getLoteId().trim().isEmpty()) {
    	        return ResponseEntity.badRequest().build();
    	    }

    	avlService.confirmarLote(request.getLoteId());
        return ResponseEntity.ok().build();
    }
}