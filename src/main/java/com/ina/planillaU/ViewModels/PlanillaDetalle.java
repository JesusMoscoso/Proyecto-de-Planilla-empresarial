package com.ina.planillaU.ViewModels;

import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;

import lombok.Data;

@Data
public class PlanillaDetalle {

    private long id_detalle_planilla;
    private String nombre_empleado;
    private String numero_cedula;
    private BigDecimal salario_base;
    private BigDecimal total_deducciones;
    private BigDecimal total_aumentos;
    private BigDecimal salario_bruto;
    private BigDecimal salario_neto;
    private LocalDate fecha;
    private BigDecimal salario_subsidio;
    private int dias_trabajados;
    private BigDecimal descuento_pension;
    private BigDecimal descuento_renta;
    private int retorno; //este es para lo que me devuelve el procedimiento

    // Constructor por defecto
    public PlanillaDetalle() {
    }


    // Constructor resumido
    public PlanillaDetalle(long id_detalle_planilla, String nombre_empleado, BigDecimal salario_base, 
            BigDecimal total_deducciones, BigDecimal total_aumentos, 
            BigDecimal salario_bruto, BigDecimal salario_neto) {
        this.id_detalle_planilla = id_detalle_planilla;
        this.nombre_empleado = nombre_empleado;
        this.salario_base = salario_base;
        this.total_deducciones = total_deducciones;
        this.total_aumentos = total_aumentos;
        this.salario_bruto = salario_bruto;
        this.salario_neto = salario_neto;
    }

    // Constructor que convierte Date a LocalDate
    public PlanillaDetalle(long id_detalle_planilla, String nombre_empleado, String numero_cedula, 
            BigDecimal salario_base, BigDecimal total_deducciones, BigDecimal total_aumentos, 
            BigDecimal salario_bruto, BigDecimal salario_neto, Date fecha, 
            BigDecimal salario_subsidio, int dias_trabajados, 
            BigDecimal descuento_pension, BigDecimal descuento_renta) {

        this.id_detalle_planilla = id_detalle_planilla;
        this.nombre_empleado = nombre_empleado;
        this.numero_cedula = numero_cedula;
        this.salario_base = salario_base;
        this.total_deducciones = total_deducciones;
        this.total_aumentos = total_aumentos;
        this.salario_bruto = salario_bruto;
        this.salario_neto = salario_neto;
        this.fecha = (fecha != null) ? fecha.toLocalDate() : null;
        this.salario_subsidio = salario_subsidio;
        this.dias_trabajados = dias_trabajados;
        this.descuento_pension = descuento_pension;
        this.descuento_renta = descuento_renta;
    }


}
