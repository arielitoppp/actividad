package com.example.demo;

import com.example.demo.model.Usuario;
import com.example.demo.util.ContextoUsuario;
import com.example.demo.util.NavegacionUtil;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class UsuariosController {
    @FXML
    private Label lblUsuario;
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtContraseña;
    @FXML
    private ComboBox<String> cmbRol;
    @FXML
    private Button btnGuardar;
    String rutaBase= "/com/example/demo";// Tu url del paquete de tu proyecto, la que esta en

    @FXML
    public void initialize() {
        cmbRol.getItems().add("Vendedor");
        cmbRol.getItems().add("Cliente");
        cmbRol.getItems().add("Administrador");
    }
    @FXML
    private void onGuardar() {
        String nombre = txtNombre.getText();
        String contraseña = txtContraseña.getText();
        String rol="";
        if(cmbRol.getValue()!=null) {
            rol = cmbRol.getValue();
        }
// 1. Simulación de autenticación (aquí validarías con tu Base de Datos)
        Usuario usuarioLogueado = new Usuario(nombre,contraseña,rol);
// 2. Guardar el usuario en el almacén global
        ContextoUsuario.getInstancia().setUsuarioActual(usuarioLogueado);
// 3. Cambiar a la vista del Dashboard/Menú Principal
        NavegacionUtil.cambiarEscena(btnGuardar, rutaBase+"/vistas/main-view.fxml");
    }
}

