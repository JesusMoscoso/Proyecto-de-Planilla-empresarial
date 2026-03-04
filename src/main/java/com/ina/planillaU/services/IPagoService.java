package com.ina.planillaU.services;

import java.util.List;

import com.ina.planillaU.ViewModels.PagosRealizados;


public interface IPagoService {

    public List<PagosRealizados>PagosAdicionales(int idDetallePlanilla);

    public List<PagosRealizados>PagosDeducciones(int id_detallePlanilla);
}
