package org.example.elviaje_del_ninja.dao;

import org.example.elviaje_del_ninja.model.Mision;

import java.sql.SQLException;
import java.util.List;

public interface MisionDao {

    void guardar(Mision mision) throws SQLException;

    List<Mision> listarTodas() throws SQLException;

    Mision buscarPorId(int idMision) throws SQLException;

    void actualizarEstado(int idMision, String nuevoEstado) throws SQLException;

    void eliminar(int idMision) throws SQLException;
}
