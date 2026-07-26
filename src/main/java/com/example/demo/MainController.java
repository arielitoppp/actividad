package com.example.demo;
import com.example.demo.model.Usuario;
import com.example.demo.util.ContextoUsuario;
import com.example.demo.util.NavegacionUtil;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.BorderPane;
import com.example.demo.util.NavegacionUtil;
public class MainController {
    String rutaBase= "com.example.demo";// Tu url del paquete de tu proyecto, la que esta en la primera

    @FXML
    private BorderPane mainContainer; // Vinculado al BorderPane principal de la ventana
    @FXML
    private Label lblUsuario;
    @FXML
    private ToggleButton tgbtnProductos;
    @FXML
    private ToggleButton tgbtnVentas;
    @FXML
    private ToggleButton tgbtnUsuarios;
    @FXML
    public void initialize() {
        Usuario usuario = ContextoUsuario.getInstancia().getUsuarioActual();
        if (usuario != null) {lblUsuario.setText(usuario.getNombre()); }
    }
    @FXML
    private void mostrarMóduloProductos() {
        tgbtnUsuarios.setSelected(false); // Deja sin presionar el toggleButton
        tgbtnVentas.setSelected(false);
        tgbtnProductos.setSelected(true); // Deja presionado el toggleButton
// Carga la pantalla de inventario en el centro del Dashboard
        NavegacionUtil.cambiarVista(mainContainer, rutaBase+"/vistas/productos-view.fxml");
    }
    @FXML
    private void mostrarMóduloVentas() {
        tgbtnUsuarios.setSelected(false);
        tgbtnVentas.setSelected(true);
        tgbtnProductos.setSelected(false);
// Carga ventas
        NavegacionUtil.cambiarVista(mainContainer, rutaBase+"/vistas/ventas-view.fxml");
    }
    @FXML
    private void mostrarModuloUsuarios() {
        tgbtnUsuarios.setSelected(true);
        tgbtnVentas.setSelected(false);
        tgbtnProductos.setSelected(false);
// Carga ventas
        NavegacionUtil.cambiarVista(mainContainer, rutaBase+"/vistas/usuarios-view.fxml");
    }
}