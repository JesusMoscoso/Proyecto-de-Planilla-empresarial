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
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Entity
@Table(name = "Pensiones")
public class Pension implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id_pension;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_empleado", nullable = false) 
    @NotNull(message = "Debes de seleccionar un empleado")
    private Empleado empleado;

    @NotNull(message = "El monto que se va a aplicar es requerido")
    @Min(value = 0,message = "El valor debe de ser un numero positivo")
    private double monto_aplicado;

    @NotNull(message = "la fecha que rige es requeridad")
    private LocalDate fecha_rige;

    @NotNull(message = "El estado de la pension es requerido" )
    private boolean activa = true; //por defecto va a estar activa

}
