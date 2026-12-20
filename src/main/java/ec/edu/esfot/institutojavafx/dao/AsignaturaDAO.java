package ec.edu.esfot.institutojavafx.dao;

import ec.edu.esfot.institutojavafx.conexiones.conectorMysql;
import ec.edu.esfot.institutojavafx.modelos.Asignatura;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class AsignaturaDAO {

    public ArrayList<Asignatura> consultarAsignaturas() throws SQLException {
        String sql = """
                SELECT id, nombre, creditos
                FROM asignaturas
                ORDER BY id
                """;

        ArrayList<Asignatura> lista = new ArrayList<>();

        try (Connection conn = conectorMysql.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new Asignatura(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getInt("creditos")
                ));
            }
        }
        return lista;
    }
}