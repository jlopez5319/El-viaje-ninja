package org.example.elviaje_del_ninja.dao;

import org.example.elviaje_del_ninja.conexion.Conexion;
import org.example.elviaje_del_ninja.model.Ninja;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class NinjaDaoImpl implements NinjaDao {

    @Override
    public void guardar(Ninja ninja) throws SQLException {
        String sql = "INSERT INTO ninja (nombre, rango, aldea, presupuesto) VALUES (?, ?, ?, ?)";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, ninja.getNombre());
            stmt.setString(2, ninja.getRango());
            stmt.setString(3, ninja.getAldea());
            stmt.setDouble(4, ninja.getPresupuesto());

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    ninja.setIdNinja(rs.getInt(1));
                }
            }
        }
    }

    @Override
    public List<Ninja> listarTodos() throws SQLException {
        List<Ninja> ninjas = new ArrayList<>();
        String sql = "SELECT id_ninja, nombre, rango, aldea, presupuesto FROM ninja ORDER BY nombre ASC";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                ninjas.add(mapearNinja(rs));
            }
        }

        return ninjas;
    }

    @Override
    public Ninja buscarPorId(int idNinja) throws SQLException {
        String sql = "SELECT id_ninja, nombre, rango, aldea, presupuesto FROM ninja WHERE id_ninja = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idNinja);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapearNinja(rs);
                }
            }
        }

        return null;
    }

    @Override
    public void eliminar(int idNinja) throws SQLException {
        String sql = "DELETE FROM ninja WHERE id_ninja = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idNinja);
            stmt.executeUpdate();
        }
    }

    private Ninja mapearNinja(ResultSet rs) throws SQLException {
        return new Ninja(
                rs.getInt("id_ninja"),
                rs.getString("nombre"),
                rs.getString("rango"),
                rs.getString("aldea"),
                rs.getDouble("presupuesto")
        );
    }
}
