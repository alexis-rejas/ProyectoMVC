package vallegrade.edu.pe.model;

import vallegrade.edu.pe.database.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

public class UsuarioDAO {

    private Connection connection;

    public UsuarioDAO() {
        try {
            this.connection = DatabaseConnection.getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

   public void crearUsuario(Usuario usuario) {
    if (usuario.getNombres() == null || usuario.getEmail() == null || usuario.getPassword() == null || usuario.getDireccion() == null || usuario.getCelular() == null) {
        JOptionPane.showMessageDialog(null, "Error: hay campos nulos. Llena todos los campos.");
        return;
    }

    String sql = "INSERT INTO usuarios (nombres, email, password, direccion, celular, provider, status) VALUES (?, ?, ?, ?, ?, ?, ?)";
    try (Connection connection = DatabaseConnection.getConnection();
         PreparedStatement stmt = connection.prepareStatement(sql)) {

        stmt.setString(1, usuario.getNombres());
        stmt.setString(2, usuario.getEmail());
        stmt.setString(3, usuario.getPassword());
        stmt.setString(4, usuario.getDireccion());
        stmt.setString(5, usuario.getCelular());
        stmt.setString(6, usuario.getProvider());
        stmt.setString(7, usuario.getStatus());

        stmt.executeUpdate();
        JOptionPane.showMessageDialog(null, "✅ Usuario creado correctamente.");

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "❌ Error al crear usuario: " + e.getMessage());
        e.printStackTrace();
    }
}



    // Leer usuarios
    public List<Usuario> listarUsuarios() {
        List<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Usuario usuario = new Usuario();
                usuario.setId(rs.getInt("id"));
                usuario.setNombres(rs.getString("nombres"));
                usuario.setEmail(rs.getString("email"));
                usuario.setPassword(rs.getString("password"));
                usuario.setDireccion(rs.getString("direccion"));
                usuario.setCelular(rs.getString("celular"));
                usuario.setProvider(rs.getString("provider"));
                usuario.setStatus(rs.getString("status"));
                usuarios.add(usuario);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return usuarios;
    }

    // Actualizar usuario
    public void actualizarUsuario(Usuario usuario) {
        String sql = "UPDATE usuarios SET nombres = ?, email = ?, password = ?, direccion = ?, celular = ?, provider = ?, status = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, usuario.getNombres());
            stmt.setString(2, usuario.getEmail());
            stmt.setString(3, usuario.getPassword());
            stmt.setString(4, usuario.getDireccion());
            stmt.setString(5, usuario.getCelular());
            stmt.setString(6, usuario.getProvider());
            stmt.setString(7, usuario.getStatus());
            stmt.setInt(8, usuario.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Eliminar usuario
    public void eliminarUsuario(int id) {
        String sql = "DELETE FROM usuarios WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}