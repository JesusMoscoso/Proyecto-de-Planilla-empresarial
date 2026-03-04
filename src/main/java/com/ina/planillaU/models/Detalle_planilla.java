package com.ina.planillaU.models;

import java.io.Serializable;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Entity
@Table(name = "Detalle_planilla")
public class Detalle_planilla implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id_detalle_planilla;

    //relacion con  nombramiento
    @ManyToOne(optional = false) 
    @JoinColumn(name = "id_nombramiento", nullable = false) 
    @NotNull(message = "El nombramiento es requerido")
    private Nombramiento nombramiento;

    //relacion con planilla
    @ManyToOne(optional = false) 
    @JoinColumn(name = "id_planilla", nullable = false) 
    @NotNull(message = "La planilla es requerida")
    private Planilla planilla;

    
    @NotNull(message = "el salario base es requerido")
    private double salario_base;

    @NotNull(message = "El salario bruto es requerido")
    private double salario_bruto;

    @NotNull(message = "El salario neto es requerido")
    private double salario_neto;

    @NotNull(message = "El salario subsidio es requerido")
    private double salario_subsidio; //

    @NotNull(message = "El total de deducciones es requerido")
    private double total_deducciones;  //puede ser null
    

    @NotNull(message = "El total de aumentos es requerido")
    private double total_aumentos; //puede ser null

    @NotNull(message ="los dias trabajados son requeridos")
    private int dias_trabajados;

    @NotNull(message = "El descuento por pension es requerido")
    private double descuento_pension; 

    @NotNull(message = "El descuento de renta es requerido")
    private double descuento_renta;

    //lista de pagos esto falta
    @OneToMany(mappedBy = "detalle_planilla")
    private List<Pago> pagos;


}
