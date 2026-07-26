package com.example.demo.util;

import com.example.demo.model.Usuario;

public class ContextoUsuario {
    // Instancia única de esta clase
    private static ContextoUsuario instancia;
    // Datos compartidos globales
    private Usuario usuarioActual;
    // Constructor privado para evitar que se creen instancias con 'new'
    private ContextoUsuario() {}
    // Método global para obtener la instancia única
    public static ContextoUsuario getInstancia() {
        if (instancia == null) {
            instancia = new ContextoUsuario();
        }
        return instancia;
    }
    // Getters y Setters para el usuario
    public Usuario getUsuarioActual() {
        return usuarioActual;
    }
    public void setUsuarioActual(Usuario usuario) {
        this.usuarioActual = usuario;
    }
    // Método útil para cerrar sesión
    public void cerrarSesion() {
        this.usuarioActual = null;
    }
}
