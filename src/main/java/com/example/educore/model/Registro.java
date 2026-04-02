package com.example.educore.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
public class Registro {
    @Id
    @NotNull(message = "el id no puede ser nulo")
    private Integer id;
    @NotBlank(message = "asegurese de completar de forma correcta el nombre")
    private String nombre;
    @NotBlank(message = "asegurese de completar de forma correcta el rut")
    private String rut;
    @NotBlank(message = "asegurese de completar de forma correcta el rol")
    private String rol;
    @NotBlank(message = "asegurese de completar de forma correcta el estado")
    private String estado;
    @NotBlank(message = "asegurese de completar de forma correcta el fecha")
    private String fecha;
    @NotBlank(message = "asegurese de completar de forma correcta el nivel")
    private String nivel;

    public Registro() {
    }

    public Registro(Integer id, String nombre, String rut, String rol, String estado, String fecha, String nivel) {
        this.id = id;
        this.nombre = nombre;
        this.rut = rut;
        this.rol = rol;
        this.estado = estado;
        this.fecha = fecha;
        this.nivel = nivel;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }
}
