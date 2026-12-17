package org.example.elviaje_del_ninja.repository;

import org.example.elviaje_del_ninja.dao.MisionDao;
import org.example.elviaje_del_ninja.dao.MisionDaoImpl;
import org.example.elviaje_del_ninja.model.Mision;

import java.sql.SQLException;
import java.util.List;

public class MisionRepository {

    private final MisionDao misionDao;

    public MisionRepository() {
        this.misionDao = new MisionDaoImpl();
    }

    public MisionRepository(MisionDao misionDao) {
        this.misionDao = misionDao;
    }

    public void guardar(Mision mision) throws SQLException {
        misionDao.guardar(mision);
    }

    public List<Mision> listarTodas() throws SQLException {
        return misionDao.listarTodas();
    }

    public Mision buscarPorId(int idMision) throws SQLException {
        return misionDao.buscarPorId(idMision);
    }

    public void actualizarEstado(int idMision, String nuevoEstado) throws SQLException {
        misionDao.actualizarEstado(idMision, nuevoEstado);
    }

    public void eliminar(int idMision) throws SQLException {
        misionDao.eliminar(idMision);
    }
}
