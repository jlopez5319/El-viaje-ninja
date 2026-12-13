package org.example.elviaje_del_ninja.repository;

import org.example.elviaje_del_ninja.dao.NinjaDao;
import org.example.elviaje_del_ninja.dao.NinjaDaoImpl;
import org.example.elviaje_del_ninja.model.Ninja;

import java.sql.SQLException;
import java.util.List;

public class NinjaRepository {

    private final NinjaDao ninjaDao;

    public NinjaRepository() {
        this.ninjaDao = new NinjaDaoImpl();
    }

    public NinjaRepository(NinjaDao ninjaDao) {
        this.ninjaDao = ninjaDao;
    }

    public void guardar(Ninja ninja) throws SQLException {
        ninjaDao.guardar(ninja);
    }

    public List<Ninja> listarTodos() throws SQLException {
        return ninjaDao.listarTodos();
    }

    public Ninja buscarPorId(int idNinja) throws SQLException {
        return ninjaDao.buscarPorId(idNinja);
    }

    public void eliminar(int idNinja) throws SQLException {
        ninjaDao.eliminar(idNinja);
    }
}
