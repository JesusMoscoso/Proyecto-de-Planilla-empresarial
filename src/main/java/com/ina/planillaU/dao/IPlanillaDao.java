package com.ina.planillaU.dao;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import com.ina.planillaU.ViewModels.PlanillaDetalle;
import com.ina.planillaU.models.Planilla;

public interface IPlanillaDao extends CrudRepository<Planilla, Long> {

    //este es para obtener los detales de planillas por el mes y el año
    @Query(value = "SELECT dp.id_detalle_planilla AS id_detalle_planilla, " +
        "CONCAT(e.nombre, ' ', e.apellido1, ' ', e.apellido2) AS nombre_empleado, " +
        "dp.salario_base, dp.total_deducciones, dp.total_aumentos, " +
        "dp.salario_bruto, dp.salario_neto " +
        "FROM Detalle_planilla dp " +
        "INNER JOIN Planillas p ON dp.id_planilla = p.id_planilla " +
        "INNER JOIN Nombramientos n ON dp.id_nombramiento = n.id_nombramiento " +
        "INNER JOIN Empleados e ON n.id_empleado = e.id_empleado " +
        "WHERE MONTH(p.fecha) = :mes AND YEAR(p.fecha) = :anio", 
    nativeQuery = true)
    List<PlanillaDetalle> obtenerDetallesPorMesYAnio(@Param("mes") int mes, @Param("anio") int anio);



    //llamamos al procedimiento almacenado
    @Procedure(name = "calculoPlanilla")
    Integer calculoPlanilla(
         @Param("fecha") LocalDate fecha,
         @Param("tipoPlanilla") String tipo_planilla,
         @Param("retorno") int retorno
    );
     
    //este va a ser para obtener los de talles de una planilla por el id de la planilla
    @Query(value = "SELECT dp.id_detalle_planilla AS id_detalle_planilla, " +
        "CONCAT(e.nombre, ' ', e.apellido1, ' ', e.apellido2) AS nombre_empleado, " +
        "dp.salario_base, dp.total_deducciones, dp.total_aumentos, " +
        "dp.salario_bruto, dp.salario_neto " +
        "FROM Detalle_planilla dp " +
        "INNER JOIN Nombramientos n ON dp.id_nombramiento = n.id_nombramiento " +
        "INNER JOIN Empleados e ON n.id_empleado = e.id_empleado " +
        "WHERE dp.id_planilla = :idPlanilla", 
        nativeQuery = true)
    List<PlanillaDetalle> obtenerDetallesPorIdPlanilla(@Param("idPlanilla") int idPlanilla);



    @Query(value = "SELECT dp.id_detalle_planilla AS id_detalle_planilla, " +
       "CONCAT(e.nombre,' ' ,e.apellido1,' ' ,e.apellido2) AS nombre_empleado, " +
       "e.num_ced AS numero_cedula, dp.salario_base, dp.total_deducciones, " +
       "dp.total_aumentos, dp.salario_bruto, dp.salario_neto,  CAST(p.fecha AS DATE) AS fecha, " +
       "dp.salario_subsidio, dp.dias_trabajados, dp.descuento_pension, dp.descuento_renta " +
       "FROM Detalle_planilla dp " +
       "INNER JOIN Planillas p ON dp.id_planilla = p.id_Planilla " +
       "INNER JOIN Nombramientos n ON dp.id_nombramiento = n.id_nombramiento " +
       "INNER JOIN Empleados e ON n.id_empleado = e.id_empleado " +
       "WHERE dp.id_detalle_planilla = :idDetalle", 
       nativeQuery = true)
    PlanillaDetalle obtenerInfoDelDetalle(@Param("idDetalle") int idDetalle);

  
    //procedimiento almacenado para calcular el aguinaldo de los empleados
    @Procedure(name = "CALCULAR_AGUINALDO")
    Integer CALCULAR_AGUINALDO(
        @Param("fecha") LocalDate fecha,
        @Param("tipoPlanilla") String tipo_planilla,
        @Param("retorno") int retorno
   );
   

  
}
