package com.ina.planillaU.web;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ina.planillaU.ViewModels.PagosRealizados;
import com.ina.planillaU.ViewModels.PlanillaDetalle;
import com.ina.planillaU.models.Planilla;
import com.ina.planillaU.services.IPagoService;
import com.ina.planillaU.services.IPlanillaService;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;



@Controller
public class PlanillaController {

    @Autowired
    private IPlanillaService planillaService;

    @Autowired
    private IPagoService pagoService;

    //pagina inicio 
    @GetMapping("/planillas")
    public String getPlanillas(Model model) {
       
        // fecha actual
        LocalDate fechaActual = LocalDate.now();

        int mes = fechaActual.getMonthValue();
        int anio = fechaActual.getYear();
        String mensaje =""; 

        List<PlanillaDetalle> detalles = planillaService.listarDetallesPorMesYAnio(mes, anio);

        // Preparar mensaje según los resultados
        if(detalles.size() <= 0){

         mensaje =  "No se encuentran planillas para la fecha actual";

        }

    
        model.addAttribute("detalles", detalles);
        model.addAttribute("mensaje", mensaje);
        model.addAttribute("fechaActual", fechaActual);
        model.addAttribute("planilla", new Planilla());

        return "Planilla/index";
    }



        
     // Cálculo de planilla
     @PostMapping("/calcular")
     public String calcular(@ModelAttribute Planilla planilla, Errors errores, Model model) {

         String mensaje ="";
   
         List<PlanillaDetalle> detalles = new ArrayList<>();

         //vamos a revisar que tipo de planilla viene
         String tipoPlanilla = planilla.getTipo_planilla();

         if ("Ordinaria".equals(tipoPlanilla)) {
            
            PlanillaDetalle planillaDetalle = planillaService.realizarCalculo(planilla);

            switch (planillaDetalle.getRetorno()) { //revisamos que me retorno
                case -1 -> {
                    mensaje = "No se encuentra ningun nombramiento activo para la fecha que se quiere calcular";
                }
                case -2 -> {
                    mensaje = "Ya existe una planilla ordinaria para el en el mes que se quiere calcular.";
                }
                case -3 ->{
                   mensaje ="Ocurrio un error al intentar realizar los calculos, por favor intente mas tarde";
                }
                default -> {
                    mensaje = "La planilla se ha calculado correctamente.";
                    detalles = planillaService.listarDetallesPorIdPlanilla(planillaDetalle.getRetorno()); //el id de la planilla
                }
            }

         }


         //si es de tipo aguinaldo
         if ("Aguinaldo".equals(tipoPlanilla)) {
            
            PlanillaDetalle planillaDetalle = planillaService.calcularAguinaldo(planilla);

            switch (planillaDetalle.getRetorno()) {
                case -0
                 -> {
                    mensaje = "El aguinaldo solo se puede calcular en noviembre o diciembre";
                }
                case -1 -> {
                    mensaje = "Ya se ah realizado el calculo del aguinaldo anteriormente para el año actual";
                }
        
                case -2 ->{
                    mensaje = "No es posible calcular el aguinaldo porque aún no se ha procesado la planilla ordinaria correspondiente al mes de noviembre.";
                }
                case -3 ->{
                    mensaje = "ocurrio un error por favor intente mas tarde";
                }
                default -> {
                    mensaje = "El aguinaldo se ah calculado sastifactoriamente.";
                    detalles = planillaService.listarDetallesPorIdPlanilla(planillaDetalle.getRetorno()); //el id de la planilla
                }
            }

         }
 
         model.addAttribute("detalles", detalles);
         model.addAttribute("mensaje", mensaje);
         model.addAttribute("fechaActual", LocalDate.now());
         model.addAttribute("planilla", planilla);
         return "Planilla/index";
     }
    


    @GetMapping("/detalle/{id}")
    public String verDetallePlanilla(@PathVariable("id") int idDetallePlanilla, Model model) {
        /*PAGOS ADICIONALES*/
        List<PagosRealizados> pagosAdicionales = pagoService.PagosAdicionales(idDetallePlanilla);

        /*DEDUCCIONES */
        List<PagosRealizados> deducciones = pagoService.PagosDeducciones(idDetallePlanilla);

        /*EL RESTO DE LA INFORMACION */
        PlanillaDetalle detallesDelNombramiento = planillaService.obtenerInformacionDelDetallePlanilla(idDetallePlanilla);

        model.addAttribute("pagosAdicionales", pagosAdicionales);

        model.addAttribute("deducciones", deducciones);

        model.addAttribute("detallesDelNombramiento", detallesDelNombramiento);

        return "Planilla/detallePlanilla";
    }


    @GetMapping("/buscarPlanillas")
    public String buscarPlanillas(
        @RequestParam("fecha") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha, Model model) {
    
   
        int mes = fecha.getMonthValue();
        int anio = fecha.getYear();

       
        List<PlanillaDetalle> detalles = planillaService.listarDetallesPorMesYAnio(mes, anio);

 
        String mensaje = "";

        if (detalles.size()<= 0) {
            mensaje= "No se encuentran planillas para el mes " + mes + " y el año " + anio;
        }
         

        // Agregar datos al modelo
        model.addAttribute("detalles", detalles);
        model.addAttribute("mensaje", mensaje);
        model.addAttribute("fechaActual", LocalDate.now());
        model.addAttribute("planilla", new Planilla());

        return "Planilla/index"; // Nombre de la vista
 
}



}

    

        
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            


