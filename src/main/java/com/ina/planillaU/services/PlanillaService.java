package com.ina.planillaU.services;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ina.planillaU.ViewModels.PlanillaDetalle;
import com.ina.planillaU.dao.IPlanillaDao;
import com.ina.planillaU.models.Planilla;

import jakarta.transaction.Transactional;



@Service
public class PlanillaService implements IPlanillaService {
    
    @Autowired
    private IPlanillaDao planillaDao;

    @Override
    public List<PlanillaDetalle> listarDetallesPorMesYAnio(int mes, int anio) {

        List<PlanillaDetalle> detalles = planillaDao.obtenerDetallesPorMesYAnio(mes, anio);

        return detalles;
    }

    //cargamos el view model para mostrar los dtos

    @Override
    @Transactional
    public PlanillaDetalle realizarCalculo(Planilla planilla) {

        Integer retorno = planillaDao.calculoPlanilla(planilla.getFecha(), planilla.getTipo_planilla(), 0);

        PlanillaDetalle planillaDetalle = new PlanillaDetalle();
        planillaDetalle.setRetorno(retorno);

        return planillaDetalle;
    }


    @Override
    public List<PlanillaDetalle> listarDetallesPorIdPlanilla(int idPlanilla) {

        List<PlanillaDetalle> detalles = planillaDao.obtenerDetallesPorIdPlanilla(idPlanilla);

        return detalles;
    }

    @Override
    public PlanillaDetalle obtenerInformacionDelDetallePlanilla(int idDetalle) {

        PlanillaDetalle detalles = planillaDao.obtenerInfoDelDetalle(idDetalle);

        return detalles;
    }

    //calcular aguinaldo
    @Override
    public PlanillaDetalle calcularAguinaldo(Planilla planilla) {
        Integer retorno = planillaDao.CALCULAR_AGUINALDO(planilla.getFecha(), planilla.getTipo_planilla(), 0);

        PlanillaDetalle planillaDetalle = new PlanillaDetalle();
        planillaDetalle.setRetorno(retorno);

        return planillaDetalle;
    }
    


}
