package com.tde.apiPullman.percistence.entity;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Table;

import lombok.Data;

import javax.persistence.Id;

@Data
@Entity
@Table(name = "tbldescargasavl")
public class Avl {

    @Id
    private Long id;

    private Integer inttipoavl;
    private String strmodemid;
    private Double flongitud_grad;
    private Double flatitud_grad;
    private Integer intvelocidad;
    private Integer intaltitud;
    private Integer intnum_sat;
    private Integer intheading;

    @Column(name = "dfecha_hora_sat")
    private LocalDateTime fechahorasat;

    private Integer inttipo_evento;
    private Integer intvariable1;

    @Column(name = "dfechahoracomputadora")
    private LocalDateTime fechaHoraComputadora;

    private Integer intstatus;

    @Column(name = "Intid_asignacion")
    private Long idAsignacion;

    // Control de envío
    @Column(name = "lote_id")
    private String loteId;

    @Column(name = "estado_envio")
    @Enumerated(EnumType.STRING)
    private EstadoEnvio estadoEnvio;
}