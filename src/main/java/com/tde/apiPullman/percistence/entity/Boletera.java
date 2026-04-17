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
@Table(name = "tbldescargasboletera")
public class Boletera {

    @Id
    @Column(name = "id_dgprs")
    private Long iddgprs;

    private Integer id_evento;
    private Integer id_ruta;
    private Integer id_origen;
    private Integer id_destino;
    private Integer id_operador;

    private Integer intfolioinicial;
    private Integer intfoliofinal;

    private Double fpreciototal;

    @Column(name = "dfechahoraboletera")
    private LocalDateTime fechaHoraBoletera;

    private String strvalidador;
    private String stridtarjeta;

    private Integer intsaldoinicialtarjeta;
    private Integer intsaldofinaltarjeta;

    private Double flongitud;
    private Double flatitud;

    // Control de envío
    @Column(name = "lote_id")
    private String loteId;

    @Column(name = "estado_envio")
    @Enumerated(EnumType.STRING)
    private EstadoEnvio estadoEnvio;
}