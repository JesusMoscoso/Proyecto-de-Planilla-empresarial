package com.ina.planillaU.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ina.planillaU.ViewModels.EmpleadoViewModel;
import com.ina.planillaU.dao.IEmpleadoDao;
import com.ina.planillaU.models.Empleado;

import jakarta.transaction.Transactional;

@Service
public class EmpleadoService implements IEmpleadoService {

    @Autowired 
    private IEmpleadoDao empleadoDao;

    @Override
    public List<EmpleadoViewModel> listarEmpleados() {
        return (List<EmpleadoViewModel>) empleadoDao.obtenerEmpleados(); 
    }

    @Override
    @Transactional
    public void guardarEmpleado(Empleado empleado) {
        empleadoDao.save(empleado);
    } 
    
}
