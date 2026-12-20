package ec.edu.esfot.institutojavafx.dao;

import ec.edu.esfot.institutojavafx.conexiones.conectorMysql;
import ec.edu.esfot.institutojavafx.modelos.Nota;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class NotaDAO {

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    public boolean registrarNota(int estudianteId, int asignaturaId, int profesorId, double calificacion)
            throws SQLException {
        if (!Double.isFinite(calificacion) || calificacion < 0.0 || calificacion > 10.0) {
            throw new IllegalArgumentException("La calificación debe estar entre 0 y 10.");
        }

        if (!usuarioDAO.esProfesor(profesorId)) {
            throw new SecurityException("Solo un usuario con perfil PROFESOR puede registrar calificaciones.");
        }

        String sql = """
                INSERT INTO notas (estudiante_id, asignatura_id, profesor_id, calificacion)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection conn = conectorMysql.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, estudianteId);
            ps.setInt(2, asignaturaId);
            ps.setInt(3, profesorId);
            ps.setDouble(4, calificacion);

            return ps.executeUpdate() == 1;
        }
    }

    public ArrayList<Nota> consultarNotasPorEstudiante(int estudianteId) throws SQLException {
        String sql = """
                SELECT n.id, n.estudiante_id, n.asignatura_id, n.profesor_id, n.calificacion,
                       CONCAT(e.nombre, ' ', e.apellido) AS nombre_estudiante,
                       a.nombre AS nombre_asignatura,
                       u.usuario AS nombre_profesor
                FROM notas n
                INNER JOIN estudiantes e ON n.estudiante_id = e.id
                INNER JOIN asignaturas a ON n.asignatura_id = a.id
                INNER JOIN usuarios u ON n.profesor_id = u.id
                WHERE n.estudiante_id = ?
                ORDER BY a.nombre
                """;

        ArrayList<Nota> lista = new ArrayList<>();

        try (Connection conn = conectorMysql.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, estudianteId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearNota(rs));
                }
            }
        }
        return lista;
    }

    public ArrayList<Nota> consultarTodasLasNotas() throws SQLException {
        String sql = """
                SELECT n.id, n.estudiante_id, n.asignatura_id, n.profesor_id, n.calificacion,
                       CONCAT(e.nombre, ' ', e.apellido) AS nombre_estudiante,
                       a.nombre AS nombre_asignatura,
                       u.usuario AS nombre_profesor
                FROM notas n
                INNER JOIN estudiantes e ON n.estudiante_id = e.id
                INNER JOIN asignaturas a ON n.asignatura_id = a.id
                INNER JOIN usuarios u ON n.profesor_id = u.id
                ORDER BY nombre_estudiante, nombre_asignatura
                """;

        ArrayList<Nota> lista = new ArrayList<>();

        try (Connection conn = conectorMysql.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearNota(rs));
            }
        }
        return lista;
    }

    private Nota mapearNota(ResultSet rs) throws SQLException {
        Nota nota = new Nota(
                rs.getInt("id"),
                rs.getInt("estudiante_id"),
                rs.getInt("asignatura_id"),
                rs.getInt("profesor_id"),
                rs.getDouble("calificacion")
        );
        nota.setNombreEstudiante(rs.getString("nombre_estudiante"));
        nota.setNombreAsignatura(rs.getString("nombre_asignatura"));
        nota.setNombreProfesor(rs.getString("nombre_profesor"));
        return nota;
    }
}