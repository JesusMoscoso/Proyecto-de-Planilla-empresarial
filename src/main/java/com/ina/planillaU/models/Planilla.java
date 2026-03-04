package com.ina.planillaU.models;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedStoredProcedureQueries;
import jakarta.persistence.NamedStoredProcedureQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureParameter;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Entity
@Table(name = "Planillas")
@NamedStoredProcedureQueries({

    @NamedStoredProcedureQuery(
        name = "calculoPlanilla",
        procedureName = "calculoPlanilla",
        parameters = {
            @StoredProcedureParameter(mode = ParameterMode.IN, name = "fecha", type = LocalDate.class),
            @StoredProcedureParameter(mode = ParameterMode.IN, name = "tipoPlanilla", type = String.class),
            @StoredProcedureParameter(mode = ParameterMode.INOUT, name = "retorno", type = Integer.class)
        }
    ),
    
    @NamedStoredProcedureQuery(
        name = "CALCULAR_AGUINALDO",
        procedureName = "CALCULAR_AGUINALDO",
        parameters = {
            @StoredProcedureParameter(mode = ParameterMode.IN, name = "fecha", type = LocalDate.class),
            @StoredProcedureParameter(mode = ParameterMode.IN, name = "tipoPlanilla", type = String.class),
            @StoredProcedureParameter(mode = ParameterMode.INOUT, name = "retorno", type = Integer.class)
        }
    )
})


public class Planilla implements Serializable {
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id_planilla;

    @DateTimeFormat(pattern="yyyy-MM-dd")
    @NotNull(message = "la fecha del periodo que se queire calcular es requeridad")
    private LocalDate fecha;

    @DateTimeFormat(pattern="yyyy-MM-dd")
    @NotNull(message = "la fecha de calculo es requerida")
    private LocalDate fecha_primer_calculo = LocalDate.now(); // fecha en la que se calcula

    @DateTimeFormat(pattern="yyyy-MM-dd")
    private LocalDate fecha_primer_pago; //fecha del primer pago

    @DateTimeFormat(pattern="yyyy-MM-dd")
    private LocalDate fecha_segundo_pago; // segundo pago

    @NotNull(message = "El tipo de planilla es obligatoria")
    private String tipo_planilla;

    //lista de detalle de planilla
    @OneToMany(mappedBy= "planilla" )
    private List<Detalle_planilla> detalle_planillas;


    

}
