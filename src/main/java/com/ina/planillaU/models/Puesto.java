package com.ina.planillaU.models;
import java.io.Serializable;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Entity
@Table(name = "Puestos")
public class Puesto implements Serializable{

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id_puesto;

    @NotNull(message = "La descripción del puesto es requerido")
    private String descripcion;

    @NotNull(message = "La categoria del puesto es requerida")
    private boolean es_categoria1;

    @NotNull(message = "El salario base es requerido")
    private double salario_base;

    @NotNull(message = "El salario global es requerido")
    private double salario_global;

    //una lista de nombramientos
    @OneToMany(mappedBy= "puesto" )
    private List<Nombramiento> nombramientos;



}
