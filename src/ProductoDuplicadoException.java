/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exception;
/**
 *
 * @author franf
 */

public class ProductoDuplicadoException extends Exception {
    private static final long serialVersionUID = 1L;

    public ProductoDuplicadoException(String mensaje) {
        super(mensaje);
    }
}