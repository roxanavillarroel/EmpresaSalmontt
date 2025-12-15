package com.duoc.empresaSalmontt.model;


public abstract class Persona implements Registrable {

    private String nombre;
    private String rut;

    public Persona(String nombre, String rut) {
        this.nombre = nombre;
        this.rut = rut;
    }
    public String getNombre() {
        return nombre;

    }

    public String getRut() {
        return rut;
    }
}
