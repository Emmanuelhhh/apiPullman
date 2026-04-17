package com.tde.apiPullman.percistence.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "tbldescargastde")
public class Tde {

    @Id
    @Column(name = "id_dgprs")
    private Long iddgprs;

    private Integer intsubidas_pta1;
    private Integer intbajadas_pta1;
    private Integer intbloqueos_pta1;
    private Integer intpablos_pta1;
    private Integer intnumapagados_pta1;

    private Integer intsubidas_pta2;
    private Integer intbajadas_pta2;
    private Integer intbloqueos_pta2;
    private Integer intpablos_pta2;
    private Integer intnumapagados_pta2;

    private Integer intnumoperador;

    // Control de envío
    @Column(name = "lote_id")
    private String loteId;

    @Column(name = "estado_envio")
    @Enumerated(EnumType.STRING)
    private EstadoEnvio estadoEnvio;
}