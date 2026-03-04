package com.ina.planillaU.models;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Entity
@Table(name = "Rentas")
public class Renta implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id_renta;

    @NotNull
    private double porcentaje;

    @NotNull
    private double limite_inferior;

    @NotNull
    private double limite_superior;
    
    @NotNull
    private int anio;

}
