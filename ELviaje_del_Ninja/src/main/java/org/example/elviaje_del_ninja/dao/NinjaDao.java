package org.example.elviaje_del_ninja.dao;

import org.example.elviaje_del_ninja.model.Ninja;

import java.sql.SQLException;
import java.util.List;

public interface NinjaDao {

    void guardar(Ninja ninja) throws SQLException;

    List<Ninja> listarTodos() throws SQLException;

    Ninja buscarPorId(int idNinja) throws SQLException;

    void eliminar(int idNinja) throws SQLException;
}
