package com.ina.planillaU.models;

import java.io.Serializable;
import java.time.LocalDate;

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
@Table(name = "Incapacidades")
public class Incapacidad implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id_incapacidad;

    @ManyToOne(optional = false) //un cliente puede tener muchas incapacidades
    @JoinColumn(name = "id_empleado", nullable = false) //con el campo id_empleado
    @NotNull(message = "Debes de seleccionar un empleado")
    private Empleado empleado;

    @NotNull(message = "La fecha de inicio de la incapacidad es requerida")
    private LocalDate fecha_inicio;

    @NotNull(message = "La fecha de fin de la incapacidad es requerida")
    private LocalDate fecha_fin;

    private String observaciones; //puede ser null
}
