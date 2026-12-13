package org.example.elviaje_del_ninja.dao;

import org.example.elviaje_del_ninja.conexion.Conexion;
import org.example.elviaje_del_ninja.model.Mision;
import org.example.elviaje_del_ninja.model.MisionAldea;
import org.example.elviaje_del_ninja.model.MisionIsla;
import org.example.elviaje_del_ninja.model.Ninja;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class MisionDaoImpl implements MisionDao {

    private static final String SELECT_BASE =
            "SELECT m.id_mision, m.titulo, m.tipo, m.recompensa_base, m.estado, " +
            "       m.aldea_destino, m.distancia_km, " +
            "       n.id_ninja, n.nombre, n.rango, n.aldea, n.presupuesto " +
            "FROM mision m " +
            "INNER JOIN ninja n ON m.id_ninja = n.id_ninja ";

    @Override
    public void guardar(Mision mision) throws SQLException {
        String sql = "INSERT INTO mision (titulo, tipo, recompensa_base, estado, aldea_destino, distancia_km, id_ninja) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, mision.getTitulo());
            stmt.setString(2, mision.getTipo());
            stmt.setDouble(3, mision.getRecompensaBase());
            stmt.setString(4, mision.getEstado());

            if (mision instanceof MisionAldea misionAldea) {
                stmt.setString(5, misionAldea.getAldeaDestino());
                stmt.setNull(6, Types.DOUBLE);
            } else if (mision instanceof MisionIsla misionIsla) {
                stmt.setNull(5, Types.VARCHAR);
                stmt.setDouble(6, misionIsla.getDistanciaKm());
            } else {
                throw new IllegalArgumentException("Tipo de misión no válido.");
            }

            stmt.setInt(7, mision.getNinjaAsignado().getIdNinja());

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    mision.setIdMision(rs.getInt(1));
                }
            }
        }
    }

    @Override
    public List<Mision> listarTodas() throws SQLException {
        List<Mision> misiones = new ArrayList<>();
        String sql = SELECT_BASE + "ORDER BY m.id_mision DESC";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                misiones.add(mapearMision(rs));
            }
        }

        return misiones;
    }

    @Override
    public Mision buscarPorId(int idMision) throws SQLException {
        String sql = SELECT_BASE + "WHERE m.id_mision = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idMision);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapearMision(rs);
                }
            }
        }

        return null;
    }

    @Override
    public void actualizarEstado(int idMision, String nuevoEstado) throws SQLException {
        String sql = "UPDATE mision SET estado = ? WHERE id_mision = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nuevoEstado);
            stmt.setInt(2, idMision);
            stmt.executeUpdate();
        }
    }

    @Override
    public void eliminar(int idMision) throws SQLException {
        String sql = "DELETE FROM mision WHERE id_mision = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idMision);
            stmt.executeUpdate();
        }
    }

    private Mision mapearMision(ResultSet rs) throws SQLException {
        Ninja ninja = new Ninja(
                rs.getInt("id_ninja"),
                rs.getString("nombre"),
                rs.getString("rango"),
                rs.getString("aldea"),
                rs.getDouble("presupuesto")
        );

        int idMision = rs.getInt("id_mision");
        String titulo = rs.getString("titulo");
        String tipo = rs.getString("tipo");
        double recompensaBase = rs.getDouble("recompensa_base");
        String estado = rs.getString("estado");

        if ("Aldea".equalsIgnoreCase(tipo)) {
            String aldeaDestino = rs.getString("aldea_destino");
            return new MisionAldea(idMision, titulo, recompensaBase, estado, ninja, aldeaDestino);
        } else if ("Isla".equalsIgnoreCase(tipo)) {
            double distanciaKm = rs.getDouble("distancia_km");
            return new MisionIsla(idMision, titulo, recompensaBase, estado, ninja, distanciaKm);
        } else {
            throw new SQLException("Tipo de misión desconocido: " + tipo);
        }
    }
}
