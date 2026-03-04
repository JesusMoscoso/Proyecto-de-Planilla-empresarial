package com.ina.planillaU.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ina.planillaU.ViewModels.PagosRealizados;
import com.ina.planillaU.models.Pago;

public interface IPagoDao extends JpaRepository<Pago, Long>  {
    
    /*AQUI OBTENEMOS LOS PAGOS ADICIONALES DE CADA DETALLE DE PLANILLA */
    @Query(value = "SELECT p.descripcion, p.monto " +
               "FROM Pagos AS p " +
               "INNER JOIN Montos_pagos mp ON p.id_monto_pago = mp.id_monto_pago " +
               "WHERE p.id_detalle_planilla = :idDetallePlanilla " +
               "AND mp.es_deduccion = 0",
       nativeQuery = true)
List<PagosRealizados> obtenerPagosAdicionales(@Param("idDetallePlanilla") int idDetallePlanilla);




    /*AQUI OBTENEMOS LAS DEDUCCIONES DE CADA DETALLE DE PLANILLA */
    @Query(value = "SELECT p.descripcion, p.monto " +
               "FROM Pagos AS p " +
               "INNER JOIN Montos_pagos mp ON p.id_monto_pago = mp.id_monto_pago " +
               "WHERE p.id_detalle_planilla = :idDetallePlanilla " +
               "AND mp.es_deduccion = 1",
       nativeQuery = true)
    List<PagosRealizados> obtenerDeducciones(@Param("idDetallePlanilla") int idDetallePlanilla);




}

