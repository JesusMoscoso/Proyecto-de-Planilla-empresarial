package com.ina.planillaU.models;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


@Data
@Entity
@Table(name = "Formacion_academica")
public class Formacion_academica implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id_formacion_academica;

    //relacion con el empleado
    @ManyToOne(optional = false) 
    @JoinColumn(name = "id_empleado", nullable = false) 
    @NotNull(message = "Debes de seleccionar un empleado")
    private Empleado empleado;

    @NotNull(message = "El nombre de la institucion es requerido")
    private String institucion;

    @NotNull(message = "El titulo obtenido es requerido")
    private String titulo_obtenido;

    @NotNull(message = "El grado academico es requerido")
    private String grado_academico;

    @NotNull(message = "El año es requerido")
    private Short anio;

    @NotNull(message = "Los puntos son requeridos")
    private Byte puntos;

    @NotNull(message = "Debes de seleccionar si es o no un titulo universitario")
    private boolean es_titulo_universitario;
}
