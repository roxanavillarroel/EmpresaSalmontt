package com.duoc.empresaSalmontt.model;

public class Proveedor implements Registrable{

    private String nombreProveedor;
    private String rubro;
    private String telefono;


    public  Proveedor(String nombreProveedor, String rubro, String telefono){
        this.nombreProveedor = nombreProveedor;
        this.rubro = rubro;
        this.telefono = telefono;
    }

    @Override
    public void mostrarResumen() {
        System.out.println("PROVEEDOR: " +nombreProveedor + " Rubro: " + rubro + " Telefono " + telefono);
    }

    @Override
    public String toString() {
        return "PROVEDOR: " +nombreProveedor +
                "| Rubro: " + rubro +
                "| Telefono: " + telefono;
    }

    public void verFactura(){
        System.out.println("Consultando factura del proveedor" +nombreProveedor);
    }
}
