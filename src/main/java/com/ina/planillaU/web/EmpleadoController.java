package com.ina.planillaU.web;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; // Import correcto para el modelo
import org.springframework.web.bind.annotation.GetMapping;

import com.ina.planillaU.ViewModels.EmpleadoViewModel;
import com.ina.planillaU.services.IEmpleadoService;

@Controller

public class EmpleadoController {

    @Autowired
    private IEmpleadoService empleadoService;

    @GetMapping("/empleados")
    public String listarEmpleados(Model model) {
        
        List<EmpleadoViewModel> empleados = empleadoService.listarEmpleados();
        model.addAttribute("empleados", empleados);

        return "Empleado/index";
    }


}
