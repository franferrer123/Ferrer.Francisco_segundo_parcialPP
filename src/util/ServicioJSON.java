/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;
import models.Proveedor;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author franf
 */
public class ServicioJSON {
    private static final String ARCHIVO_PROVEEDORES = "proveedores.json";
    
    public static List<Proveedor> cargarProveedores() {
        List<Proveedor> listaAuxiliar = new ArrayList<>();
        File archivo = new File(ARCHIVO_PROVEEDORES);
        if (!archivo.exists()) {
            System.out.println("El archivo proveedores.json no existe en la raiz.");
            return listaAuxiliar;
        }
        try (BufferedReader lector = new BufferedReader(new FileReader(archivo))) {
            String linea;
            int id = 0;
            String razonSocial = "";
            String telefono = "";
            String email = "";
            String ciudad = "";
            while ((linea = lector.readLine()) != null) {
                linea = linea.trim();
                String[] partes = linea.split(":");
                if (partes.length >= 2) {
                    String valorLimpio = partes[1].replace("\"", "").replace(",", "").trim();
                    if (partes[0].contains("id")) {
                        id = Integer.parseInt(valorLimpio);
                    } 
                    else if (partes[0].contains("razonSocial")) {
                        razonSocial = valorLimpio;
                    } 
                    else if (partes[0].contains("telefono")) {
                        telefono = valorLimpio;
                    } 
                    else if (partes[0].contains("email")) {
                        email = valorLimpio;
                    } 
                    else if (partes[0].contains("ciudad")) {
                        ciudad = valorLimpio;
                    }
                }
                if (linea.equals("},") || linea.equals("}")) {
                    Proveedor p = new Proveedor(id, razonSocial, telefono, email, ciudad);
                    listaAuxiliar.add(p);
                }
            }
        } 
        catch (Exception e) {
            System.out.println("Error al intentar cargar proveedores: " + e.getMessage());
        }
        
        return listaAuxiliar;
    }
}