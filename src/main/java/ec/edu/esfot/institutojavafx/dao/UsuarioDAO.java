package ec.edu.esfot.institutojavafx.dao;

import ec.edu.esfot.institutojavafx.conexiones.conectorMysql;
import ec.edu.esfot.institutojavafx.modelos.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {

    public Usuario autenticar(String usuario, String contrasenaPlano) throws SQLException {
        String sql = """
                SELECT id, usuario, perfil, estudiante_id
                FROM usuarios
                WHERE usuario = ? AND contrasena = SHA2(?, 256)
                """;

        try (Connection conn = conectorMysql.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, usuario);
            ps.setString(2, contrasenaPlano);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }

                int estId = rs.getInt("estudiante_id");
                Integer estudianteId = rs.wasNull() ? null : estId;

                return new Usuario(
                        rs.getInt("id"),
                        rs.getString("usuario"),
                        rs.getString("perfil"),
                        estudianteId
                );
            }
        }
    }

    public boolean esProfesor(int usuarioId) throws SQLException {
        String sql = "SELECT perfil FROM usuarios WHERE id = ?";

        try (Connection conn = conectorMysql.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, usuarioId);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && "PROFESOR".equalsIgnoreCase(rs.getString("perfil"));
            }
        }
    }

}
