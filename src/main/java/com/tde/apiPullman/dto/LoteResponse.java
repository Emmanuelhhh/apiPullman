package com.tde.apiPullman.dto;

import java.util.List;

import lombok.Data;

@Data
public class LoteResponse<T> {

    private String loteId;
    private List<T> registros;

    public LoteResponse(String loteId, List<T> registros) {
        this.loteId = loteId;
        this.registros = registros;
    }

    // getters/setters
}