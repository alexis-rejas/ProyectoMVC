package vallegrade.edu.pe.service;

import vallegrade.edu.pe.model.Usuario;
import vallegrade.edu.pe.model.UsuarioDAO;

import java.util.List;

public class UsuarioService {
    private UsuarioDAO usuarioDAO;

    public UsuarioService() {
        this.usuarioDAO = new UsuarioDAO();
    }

    // Crear usuario
    public void crearUsuario(Usuario usuario) {
        usuarioDAO.crearUsuario(usuario);
    }

    // Obtener todas los usuarios
    public List<Usuario> obtenerUsuarios() {
        return usuarioDAO.listarUsuarios();
    }

    // Actualizar usuario
    public void actualizarUsuario(Usuario usuario) {
        usuarioDAO.actualizarUsuario(usuario);
    }

    // Eliminar usuario
    public void eliminarUsuario(int id) {
        usuarioDAO.eliminarUsuario(id);
    }
}