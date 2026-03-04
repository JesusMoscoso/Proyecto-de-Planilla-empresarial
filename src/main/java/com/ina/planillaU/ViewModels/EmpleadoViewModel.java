package com.ina.planillaU.ViewModels;

import java.sql.Date;
import java.time.LocalDate;

import lombok.Data;

@Data 
public class EmpleadoViewModel {

    private Integer idEmpleado;

    private String nombreCompleto;

    private String numCed;

    private String telefono;

    private String email;

    private LocalDate fechaIngreso;

    public EmpleadoViewModel(Integer idEmpleado, String nombreCompleto, String numCed, String telefono, String email, Date fechaIngreso) {
        this.idEmpleado = idEmpleado;
        this.nombreCompleto = nombreCompleto;
        this.numCed = numCed;
        this.telefono = telefono;
        this.email = email;
        this.fechaIngreso = (fechaIngreso != null) ? fechaIngreso.toLocalDate() : null;
    }
    
}
