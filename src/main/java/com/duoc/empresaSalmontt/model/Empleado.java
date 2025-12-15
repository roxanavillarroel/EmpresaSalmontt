package com.duoc.empresaSalmontt.model;

public class Empleado extends Persona{

    private double salario;
    private String cargo;
    private String area;

    public Empleado(String nombre, String rut, double salario, String cargo, String area) {
        super (nombre, rut);
        this.salario = salario;
        this.cargo = cargo;
        this.area = area;
    }

    @Override
    public void mostrarResumen(){
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "EMPLEADO: " +getNombre() + " | RUT: " +getRut() +
                " | Salario: $ " + salario +
                " | Cargo: " + cargo +
                " | Area: " + area;
    }

    public void aplicarBono(){
        System.out.println("Se aplica bono al empleado del mes: " + getNombre());
    }
}
