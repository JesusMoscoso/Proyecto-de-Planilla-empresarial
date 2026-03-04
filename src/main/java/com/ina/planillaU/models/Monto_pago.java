package com.ina.planillaU.models;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "Montos_pagos")
public class Monto_pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id_monto_pago;


    private String descripcion;

    private boolean es_deduccion;

    private boolean es_porcentaje;

    private double valor;

    private int categoria;

    private boolean incluye_anios;

    private boolean utiliza_puntos;

    private boolean  activa;

    //lista de pagos
    @OneToMany(mappedBy= "monto_pago" )
    private List<Pago> pagos;

}
