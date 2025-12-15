package com.duoc.empresaSalmontt.ui;


import com.duoc.empresaSalmontt.data.GestorEntidades;
import com.duoc.empresaSalmontt.model.Empleado;
import com.duoc.empresaSalmontt.model.Proveedor;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        GestorEntidades gestor = new GestorEntidades();

        boolean seguir = true;
        while (seguir) {

            String [] opciones = {
                    "AGREGAR EMPLEADO",
                    "AGREGAR PROVEEDOR",
                    "MOSTRAR INGRESOS",
                    "SALIR"
            };

            int opcion = JOptionPane.showOptionDialog(
                    null,
                    " BIENVENIDOS A EMPRESA SALMONTT  || Seleccione una opcion: ",
                    "EMPRESA SALMONTT",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );
            if (opcion == 0){
                String nombre =  JOptionPane.showInputDialog("Ingrese el nombre del empleado: ");
                if (nombre == null) continue;

                String rut =  JOptionPane.showInputDialog("Ingrese el rut del empleado: ");
                if (rut == null) continue;

                String cargo =  JOptionPane.showInputDialog("Ingrese el cargo del empleado:");
                if (cargo == null) continue;

                String area = JOptionPane.showInputDialog("Ingrese el area del empleado:");
                if (area == null) continue;

                String salarioStr = JOptionPane.showInputDialog(" Salario del empleado:");
                if (salarioStr == null) continue;

                try{
                    double salario = Double.parseDouble(salarioStr);
                    Empleado emp = new Empleado(nombre, rut, salario, cargo, area);
                    gestor.agregarEntidad(emp);
                }catch (NumberFormatException e){
                    JOptionPane.showMessageDialog(null,
                            "Por favor ingrese un numero de salario.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                }

            }else if (opcion == 1){

                String nombre =  JOptionPane.showInputDialog("Ingrese el nombre del proveedor: ");
                if (nombre == null) continue;

                String rubro =  JOptionPane.showInputDialog("Ingrese el rubro del proveedor: ");
                if (rubro == null) continue;

                String telefono =  JOptionPane.showInputDialog("Ingrese el telefono del proveedor: ");
                if (telefono == null) continue;

                Proveedor pro = new Proveedor(nombre, rubro, telefono);
                gestor.agregarEntidad(pro);

            }else if (opcion == 2){

                String resumen = gestor.resumenComotexto();
                if (resumen.isEmpty()){
                    resumen = "No hay entidades registradas";
                }

                JOptionPane.showMessageDialog(
                        null,
                        resumen,
                        "RESUMEN DE ENTIDADES",
                        JOptionPane.INFORMATION_MESSAGE);

                System.out.println("===== RESUMEN DE ENTIDADES =====");
                gestor.mostrarTodasLasEntidades();

            }else {
                seguir = false;
            }
        }
    }
}