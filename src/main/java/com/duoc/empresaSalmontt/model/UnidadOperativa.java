package com.duoc.empresaSalmontt.model;

public abstract class UnidadOperativa {

    protected String nombreEmpresa;
    protected String comuna;

    public UnidadOperativa(String nombreEmpresa, String comuna) {
        this.nombreEmpresa = nombreEmpresa;
        this.comuna = comuna;
    }

    public String getNombreEmpresa() {
        return nombreEmpresa;
    }

    public String getComuna() {
        return comuna;
    }

    @Override
    public String toString() {
        return " EMPRESA " + nombreEmpresa + ", " + comuna;
    }

    public abstract void mostrarResumen();
}
