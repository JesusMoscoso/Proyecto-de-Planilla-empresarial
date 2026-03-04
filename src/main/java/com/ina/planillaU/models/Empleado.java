
package com.ina.planillaU.models;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
@Entity
@Table(name = "Empleados")
public class Empleado implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id_empleado;

    @NotEmpty(message = "El número de cédula del empleado es requerido.")
    private String num_ced;

    @NotBlank(message = "El nombre del empleado es requerido.")
    private String nombre;

    @NotBlank(message = "El primer apellido del empleado es requerido.")
    private String apellido1;

    @NotBlank(message = "El segundo apellido del empleado es requerido.")
    private String apellido2;

    @NotEmpty(message = "La fecha de nacimiento es requerida.")
    private LocalDate fecha_nacimiento;

    @NotEmpty(message = "La dirección del empleado es requerida.")
    private String direccion;

    @Pattern(regexp = "^[0-9]{8}$", message = "El teléfono debe incluir 8 dígitos.")
    @NotEmpty(message = "El número de teléfono es requerido.")
    private String telefono;

    @NotEmpty(message = "El correo electrónico es requerido.")
    @Email(message = "El formato del correo electrónico es inválido.")
    private String email;

    @NotNull (message = "La fecha de ingreso es requerida.")
    private LocalDate fecha_ingreso;

    private LocalDate fecha_retiro; // Este campo puede ser null

    @NotNull(message = "el total de puentps es requerido")
    private int total_puntos;

    //listas

    @OneToMany(mappedBy = "empleado")
    private List<Incapacidad> incapacidades = new ArrayList<>();

    @OneToMany(mappedBy = "empleado")
    private List<Pension> pensiones = new ArrayList<>();

    @OneToMany(mappedBy = "empleado")
    private List<Formacion_academica> formaciones_academicas = new ArrayList<>();

    @OneToMany(mappedBy = "empleado")
    private List<Nombramiento> nombramientos = new ArrayList<>();

    @OneToMany(mappedBy = "empleado")
    private List<Permiso> permisos = new ArrayList<>();

}
