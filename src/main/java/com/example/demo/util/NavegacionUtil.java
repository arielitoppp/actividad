package com.example.demo.util;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import java.io.IOException;
public class NavegacionUtil {
    public static Object cambiarVista(BorderPane contenedorPrincipal,String rutaFxml) {
        try {
            FXMLLoader loader = new
                    FXMLLoader(NavegacionUtil.class.getResource(rutaFxml));
            Parent nuevaVista = loader.load();
            contenedorPrincipal.setCenter(nuevaVista);
            return loader.getController();

        }catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void cambiarEscena(Button btnGuardar, String s) {
    }
}
