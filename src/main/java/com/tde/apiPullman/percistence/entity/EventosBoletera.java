package com.tde.apiPullman.percistence.entity;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "tbleventosboletera")
public class EventosBoletera {

    @Id
    @Column(name = "id_dgprs")
    private Long idDgprs;

    private Integer id_evento;
    private Integer ifolioevento;
    private Integer id_ruta;
    private Integer id_operador;
    private String strdato;

    @Column(name = "dfechahoraboletera")
    private LocalDateTime fechaHoraBoletera;

    private Integer id_compilacion;
    private Double flongitud;
    private Double flatitud;
    private Integer intnumsat;
    private Integer intfirmwareboletera;

    // Control de envío
    @Column(name = "lote_id")
    private String loteId;

    @Column(name = "estado_envio")
    @Enumerated(EnumType.STRING)
    private EstadoEnvio estadoEnvio;
}