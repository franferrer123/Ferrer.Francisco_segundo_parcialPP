/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author franf
 */
public class Electronico extends Producto {
    private int garantiaMeses;

    public Electronico(String codigo, String marca, String modelo, double precio, int stock, Proveedor proveedorAsociado, int garantiaMeses) {
        super(codigo, marca, modelo, precio, stock, proveedorAsociado);
        this.garantiaMeses = garantiaMeses;
    }

    @Override
    public String obtenerTipo() {
        return "Electronico";
    }

    public int getGarantiaMeses() { 
        return garantiaMeses; 
    }
    public void setGarantiaMeses(int garantiaMeses) { 
        this.garantiaMeses = garantiaMeses; 
    }
}
    
