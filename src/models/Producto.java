/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;
import java.io.Serializable;
/**
 *
 * @author franf
 */
public abstract class Producto implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String codigo;
    private String marca;
    private String modelo;
    private double precio;
    private int stock;
    private Proveedor proveedorAsociado;
    
    public Producto(String codigo, String marca, String modelo, double precio, int stock, Proveedor proveedorAsociado) {
        this.codigo = codigo;
        this.marca = marca;
        this.modelo = modelo;
        this.precio = precio;
        this.stock = stock;
        this.proveedorAsociado = proveedorAsociado;
    }
    
    public abstract String obtenerTipo();

    public String getCodigo() { 
        return codigo; 
    }
    public String getMarca() { 
        return marca; 
    }
    public void setMarca(String marca) { 
        this.marca = marca; 
    }
    public String getModelo() { 
        return modelo; 
    }
    public void setModelo(String modelo) { 
        this.modelo = modelo; 
    }
    public double getPrecio() { 
        return precio; 
    }
    public void setPrecio(double precio) { 
        this.precio = precio; 
    }
    public int getStock() { 
        return stock; 
    }
    public void setStock(int stock) { 
        this.stock = stock; 
    }
    public Proveedor getProveedorAsociado() { 
        return proveedorAsociado; 
    }
    public void setProveedorAsociado(Proveedor proveedorAsociado) { 
        this.proveedorAsociado = proveedorAsociado; 
    }

    public String getNombreProveedor() {
        if (proveedorAsociado != null) {
            return proveedorAsociado.getRazonSocial();
        }
        return "Sin proveedor";
    }
}

