package com.ina.planillaU.services;
import java.util.List;



import com.ina.planillaU.ViewModels.PlanillaDetalle;
import com.ina.planillaU.models.Planilla;

public interface IPlanillaService {

    //este va a funcionar para filtar por mes y año
    public List<PlanillaDetalle>listarDetallesPorMesYAnio(int mes, int anio);

    public PlanillaDetalle realizarCalculo(Planilla planilla);

    public List<PlanillaDetalle> listarDetallesPorIdPlanilla(int idPlanilla);

    public PlanillaDetalle obtenerInformacionDelDetallePlanilla(int idDetalle);
    
    //este es para realizar los calculos de aguinaldo para los empleados
    public PlanillaDetalle calcularAguinaldo(Planilla planilla);

}
