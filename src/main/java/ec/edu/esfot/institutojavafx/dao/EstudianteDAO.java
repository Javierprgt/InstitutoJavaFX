package ec.edu.esfot.institutojavafx.dao;

import ec.edu.esfot.institutojavafx.conexiones.conectorMysql;
import ec.edu.esfot.institutojavafx.modelos.Estudiante;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class EstudianteDAO {

    public ArrayList<Estudiante> consultarEstudiantes() throws SQLException {
        String sql = """
                SELECT id, nombre, apellido, carrera, edad, promedio
                FROM estudiantes
                ORDER BY id
                """;

        ArrayList<Estudiante> lista = new ArrayList<>();

        try (Connection conn = conectorMysql.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new Estudiante(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("carrera"),
                        rs.getInt("edad"),
                        rs.getDouble("promedio")
                ));
            }
        }
        return lista;
    }
}