package com.duoc.empresaSalmontt.model;

public class CentroCultivo extends UnidadOperativa implements Registrable{

    private double toneladasProduccion;

    public CentroCultivo(String nombreEmpresa, String comuna,  double toneladas) {
        super(nombreEmpresa, comuna);
        this.toneladasProduccion = toneladasProduccion;
    }

    @Override
    public void mostrarResumen(){
        System.out.println(toString());
    }

    @Override
    public String toString(){
        return  "CENTRO DE CULTIVO: " + getNombreEmpresa() +
                " | Comuna: " + getComuna() +
                " | Produccion Anual: "+ toneladasProduccion +" toneladas.";
    }
}
