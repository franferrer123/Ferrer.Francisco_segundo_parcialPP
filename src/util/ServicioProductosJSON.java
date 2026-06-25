/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;
import models.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author franf
 */

public class ServicioProductosJSON {
    private static final String ARCHIVO_PRODUCTOS = "src/productos.json";

    public static <T extends Producto> void guardarProductos(List<T> lista) {
        try (BufferedWriter escritor = new BufferedWriter(new FileWriter(ARCHIVO_PRODUCTOS))) {
            escritor.write("[\n"); 
            for (int i = 0; i < lista.size(); i++) {
                Producto p = lista.get(i);
                escritor.write("  {\n");
                escritor.write("    \"tipo\": \"" + p.obtenerTipo() + "\",\n");
                escritor.write("    \"codigo\": \"" + p.getCodigo() + "\",\n");
                escritor.write("    \"marca\": \"" + p.getMarca() + "\",\n");
                escritor.write("    \"modelo\": \"" + p.getModelo() + "\",\n");
                escritor.write("    \"precio\": " + p.getPrecio() + ",\n");
                escritor.write("    \"stock\": " + p.getStock() + ",\n");
                escritor.write("    \"proveedorId\": " + p.getProveedorAsociado().getId() + ",\n");
                escritor.write("    \"proveedorRazonSocial\": \"" + p.getProveedorAsociado().getRazonSocial() + "\",\n");
                if (p instanceof Electronico) {
                    Electronico e = (Electronico) p;
                    escritor.write("    \"garantiaMeses\": " + e.getGarantiaMeses() + "\n");
                } 
                else if (p instanceof Alimenticio) {
                    Alimenticio a = (Alimenticio) p;
                    escritor.write("    \"fechaVencimiento\": \"" + a.getFechaVencimiento() + "\"\n");
                }
                if (i < lista.size() - 1) {
                    escritor.write("  },\n");
                } else {
                    escritor.write("  }\n");
                }
            }
            escritor.write("]"); 
        } 
        catch (IOException e) {
            System.out.println("Error al intentar guardar productos en JSON: " + e.getMessage());
        }
    }
    public static List<Producto> cargarProductos(List<Proveedor> listaProveedores) {
        List<Producto> listaAuxiliar = new ArrayList<>();
        File archivo = new File(ARCHIVO_PRODUCTOS);
        if (!archivo.exists()) {
            return listaAuxiliar; 
        }
        try (BufferedReader lector = new BufferedReader(new FileReader(archivo))) {
            String linea;
            String tipo = "";
            String codigo = "";
            String marca = "";
            String modelo = "";
            double precio = 0;
            int stock = 0;
            int proveedorId = 0;
            int garantiaMeses = 0;
            String fechaVencimiento = "";
            while ((linea = lector.readLine()) != null) {
                linea = linea.trim();

                // 1. Cortamos la línea por los dos puntos
                String[] partes = linea.split(":");
                
                // 2. Si la línea tiene los dos puntos, procesamos el valor de la derecha (posición)
                if (partes.length >= 2) {
                    // Agarramos solo el texto de la derecha y le limpiamos las comillas y comas
                    String valorLimpio = partes[1].replace("\"", "").replace(",", "").trim();

                    // Evaluamos la mitad izquierda (posición) para saber qué campo es
                    if (partes[0].contains("tipo")) {
                        tipo = valorLimpio;
                    } 
                    else if (partes[0].contains("codigo")) {
                        codigo = valorLimpio;
                    } 
                    else if (partes[0].contains("marca")) {
                        marca = valorLimpio;
                    } 
                    else if (partes[0].contains("modelo")) {
                        modelo = valorLimpio;
                    } 
                    else if (partes[0].contains("precio")) {
                        precio = Double.parseDouble(valorLimpio);
                    } 
                    else if (partes[0].contains("stock")) {
                        stock = Integer.parseInt(valorLimpio);
                    } 
                    else if (partes[0].contains("proveedorId")) {
                        proveedorId = Integer.parseInt(valorLimpio);
                    } 
                    else if (partes[0].contains("garantiaMeses")) {
                        garantiaMeses = Integer.parseInt(valorLimpio);
                    } 
                    else if (partes[0].contains("fechaVencimiento")) {
                        fechaVencimiento = valorLimpio;
                    }
                }
                
                // 3. Si la línea es una llave de cierre, creamos el objeto correspondiente
                if (linea.equals("},") || linea.equals("}")) {
                    Proveedor proveedorAsociado = null;
                    for (Proveedor prov : listaProveedores) {
                        if (prov.getId() == proveedorId) {
                            proveedorAsociado = prov;
                            break;
                        }
                    }

                    if (tipo.equals("Electronico")) {
                        listaAuxiliar.add(new Electronico(codigo, marca, modelo, precio, stock, proveedorAsociado, garantiaMeses));
                    } 
                    else if (tipo.equals("Alimenticio")) {
                        listaAuxiliar.add(new Alimenticio(codigo, marca, modelo, precio, stock, proveedorAsociado, fechaVencimiento));
                    }
                }
            }
        } 
        catch (Exception e) {
            System.out.println("Error al intentar cargar productos desde JSON: " + e.getMessage());
        }
        return listaAuxiliar;
    }
}
   
