package com.duoc.empresaSalmontt.data;

import com.duoc.empresaSalmontt.model.*;

import java.util.ArrayList;
import java.util.List;

public class GestorEntidades {

    // lista polimorfica
    private ArrayList<Registrable> entidades;

    public GestorEntidades() {
        entidades = new ArrayList<>();
    }

    public void agregarEntidad(Registrable entidad ) {
        entidades.add(entidad);
    }

    public List<Registrable> getEntidades() {
        return entidades;
    }

    public void cargarEjemplos(){
        entidades.add(new CentroCultivo("EntrePez", "Calbuco", 6000));
        entidades.add(new PlantaProceso("Planta Sur", "Puerto Montt", 230));
        entidades.add(new Empleado("Jose Villarroel", "12,755.820-1", 950000, "Supervisor", "Bodega"));
        entidades.add(new Proveedor("MarProve", "Refrigeracio", "+569 81762990"));
    }

    public String resumenComotexto(){
        StringBuilder sb = new StringBuilder();
        int i = 1;
        for(Registrable t : entidades){
            sb.append("===== REGISTRO ").append(i).append(" =====\n");
            sb.append(t.toString()).append("\n");
            i++;
        }
        return sb.toString();
    }

    public String mostrarTodasLasEntidades(){
        for (Registrable t : entidades) {
            t.mostrarResumen();

            if (t instanceof Empleado) {
                Empleado emp = (Empleado) t;
                emp.aplicarBono();

            } else if (t instanceof  Proveedor) {
                Proveedor p = (Proveedor) t;
                p.verFactura();
            }
            System.out.println();
        }
        return "";
    }

}
