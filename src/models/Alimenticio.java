/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author franf
 */
public class Alimenticio extends Producto {
    private String fechaVencimiento;

    public Alimenticio(String codigo, String marca, String modelo, double precio, int stock, Proveedor proveedorAsociado, String fechaVencimiento) {
        super(codigo, marca, modelo, precio, stock, proveedorAsociado);
        this.fechaVencimiento = fechaVencimiento;
    }

    @Override
    public String obtenerTipo() {
        return "Alimenticio";
    }

    public String getFechaVencimiento() { 
        return fechaVencimiento; 
    }
    public void setFechaVencimiento(String fechaVencimiento) { 
        this.fechaVencimiento = fechaVencimiento; 
    }
}