package com.ina.planillaU.ViewModels;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class PagosRealizados {

    private String descripcion;
    
    private BigDecimal monto;

    public PagosRealizados() {
    }


    public PagosRealizados(String descripcion, BigDecimal monto) {
        this.descripcion = descripcion;
        this.monto = monto;
    }


}
