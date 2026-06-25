/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tienda;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

/**
 *
 * @author franf
 */

public class TiendaComercial extends Application {
    private static Scene escenaPrincipal;

    @Override
    public void start(Stage escenario) throws IOException {
        Parent raiz = FXMLLoader.load(getClass().getResource("/views/principal.fxml"));        
        escenaPrincipal = new Scene(raiz, 850, 600);
        escenario.setScene(escenaPrincipal);
        escenario.setTitle("Sistema de Gestion - Tienda Comercial");
        escenario.setOnCloseRequest(evento -> {
            System.out.println("Programa cerrado desde la interfaz grafica de Windows.");
        });
        escenario.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
