package com.ina.planillaU.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ina.planillaU.ViewModels.EmpleadoViewModel;
import com.ina.planillaU.models.Empleado;


public interface IEmpleadoDao extends JpaRepository<Empleado, Long> {

    
    @Query(value = "SELECT " +
    "id_empleado, " +
    "CONCAT(nombre, ' ', apellido1, ' ', apellido2) AS nombreCompleto, " +
    "num_ced, telefono, email, CAST(fecha_ingreso AS DATE) AS fecha_ingreso " +
    "FROM EMPLEADOS", 
    nativeQuery = true)
    List<EmpleadoViewModel> obtenerEmpleados();


   



    
}
