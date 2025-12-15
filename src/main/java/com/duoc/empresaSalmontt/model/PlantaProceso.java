package com.duoc.empresaSalmontt.model;

public class PlantaProceso extends UnidadOperativa implements Registrable{

    private double capacidadProceso;

    public PlantaProceso(String nombreEmpresa, String comuna, double capacidadProceso) {
        super(nombreEmpresa, comuna);
        this.capacidadProceso = capacidadProceso;
    }


    @Override
    public void mostrarResumen(){
        System.out.println(toString());
    }

    @Override
    public String toString(){
        return "PLANTA DE PROCESO" +getNombreEmpresa()+
                " | Comuna: " +getComuna()+
                " | Capacidad: " +capacidadProceso+ "toneladas/dia";
    }


}
