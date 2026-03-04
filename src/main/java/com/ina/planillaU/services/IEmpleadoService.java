package com.ina.planillaU.services;

import java.util.List;

import com.ina.planillaU.ViewModels.EmpleadoViewModel;
import com.ina.planillaU.models.Empleado;

public interface IEmpleadoService {

   public List<EmpleadoViewModel> listarEmpleados();

   public void guardarEmpleado(Empleado empleado);
    
}
