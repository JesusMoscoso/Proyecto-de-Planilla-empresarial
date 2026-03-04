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
@Table(name = "Pagos")
public class Pago implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id_pago;

    //relacion con detalle de planillas
    @ManyToOne(optional = false) 
    @JoinColumn(name = "id_detalle_planilla", nullable = false) 
    @NotNull(message = "El detalle de planilla es requerido")
    private Detalle_planilla detalle_planilla;

    //relacion con montos pagos
    @ManyToOne(optional = false) 
    @JoinColumn(name = "id_monto_pago", nullable = false) 
    @NotNull(message = "El monto pago  es requerido")
    private Monto_pago monto_pago;

    @NotNull(message = "La descripcion es requerida")
    private String descripcion;

    @NotNull(message = "El monto es requerido")
    private double monto;

}
