package vallegrade.edu.pe.controller;

import vallegrade.edu.pe.model.Usuario;
import vallegrade.edu.pe.service.UsuarioService;

import java.util.List;

public class UsuarioController {
    private UsuarioService usuarioService;

    public UsuarioController() {
        this.usuarioService = new UsuarioService();
    }

    // Crear usuario
    public void crearUsuario(Usuario usuario) {
        usuarioService.crearUsuario(usuario);
    }

    // Obtener usuarios
    public List<Usuario> listarUsuarios() {
        return usuarioService.obtenerUsuarios();
    }

    // Actualizar usuario
    public void actualizarUsuario(Usuario usuario) {
        usuarioService.actualizarUsuario(usuario);
    }

    // Eliminar usuario
    public void eliminarUsuario(int id) {
        usuarioService.eliminarUsuario(id);
    }
}