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
@Table(name = "Permisos")
public class Permiso implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id_permiso;

    //relacion con el empleado
    @ManyToOne(optional = false) 
    @JoinColumn(name = "id_empleado", nullable = false) 
    @NotNull(message = "Debes de seleccionar un empleado")
    private Empleado empleado;

    @NotNull(message = "La fecha de inicio es requerida")
    private LocalDate fecha_inicio;

    @NotNull(message = "La fecha de fin es requerida")
    private LocalDate fecha_fin;

    private String observaciones; //puede ser null

    @NotNull(message = "El tipo de permiso es requerido")
    private boolean con_goce;


}
