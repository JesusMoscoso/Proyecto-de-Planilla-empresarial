package com.ina.planillaU.models;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Entity
@Table(name = "Nombramientos")
public class Nombramiento implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id_nombramiento;

    //relacion con empleado
    @ManyToOne(optional = false) 
    @JoinColumn(name = "id_empleado", nullable = false) 
    @NotNull(message = "Debes de seleccionar un empleado")
    private Empleado empleado;

    //relacion conpuestos
    @ManyToOne(optional = false) 
    @JoinColumn(name = "id_puesto", nullable = false) 
    @NotNull(message = "El puesto es requerido")
    private Puesto puesto;

    @NotNull(message = "La fecha de inicio es requerida")
    @FutureOrPresent(message = "La fecha de inicio no puede ser anterior a la fecha actual")
    private LocalDate fecha_inicio;

    private LocalDate fecha_fin;

    @NotNull(message = "El tipo de salario es requerido")
    private boolean es_salario_global;

    @OneToMany(mappedBy = "nombramiento")
    private List<Detalle_planilla> detallesPlanilla;

}
