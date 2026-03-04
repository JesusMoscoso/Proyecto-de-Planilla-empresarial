package com.ina.planillaU.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ina.planillaU.ViewModels.PagosRealizados;
import com.ina.planillaU.dao.IPagoDao;

@Service
public class PagoService implements IPagoService{

    @Autowired
    private IPagoDao pagoDao;

    //pagos adicionales
    @Override
    public List<PagosRealizados> PagosAdicionales(int id_detallePlanilla) {
    
        List<PagosRealizados> pagosAdicionales = pagoDao.obtenerPagosAdicionales(id_detallePlanilla);

        return pagosAdicionales;

    }
    
    //pagos de deducciones
    @Override
    public List<PagosRealizados> PagosDeducciones(int id_detallePlanilla) {

        List<PagosRealizados> deducciones = pagoDao.obtenerDeducciones(id_detallePlanilla);

        return deducciones;

    }





    
}    
