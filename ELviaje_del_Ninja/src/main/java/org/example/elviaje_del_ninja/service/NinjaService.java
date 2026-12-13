package org.example.elviaje_del_ninja.service;

import org.example.elviaje_del_ninja.model.Ninja;
import org.example.elviaje_del_ninja.repository.NinjaRepository;

import java.sql.SQLException;
import java.util.List;

public class NinjaService {

    private final NinjaRepository ninjaRepository;

    public NinjaService() {
        this.ninjaRepository = new NinjaRepository();
    }

    public NinjaService(NinjaRepository ninjaRepository) {
        this.ninjaRepository = ninjaRepository;
    }

    public void guardar(Ninja ninja) throws SQLException {
        if (ninja == null) {
            throw new IllegalArgumentException("El ninja no puede ser nulo.");
        }
        if (ninja.getNombre() == null || ninja.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio.");
        }
        if (ninja.getRango() == null || ninja.getRango().isBlank()) {
            throw new IllegalArgumentException("El rango es obligatorio.");
        }
        if (ninja.getAldea() == null || ninja.getAldea().isBlank()) {
            throw new IllegalArgumentException("La aldea es obligatoria.");
        }
        if (ninja.getPresupuesto() <= 0) {
            throw new IllegalArgumentException("El presupuesto debe ser mayor a 0.");
        }

        ninja.setNombre(ninja.getNombre().trim());
        ninja.setRango(ninja.getRango().trim());
        ninja.setAldea(ninja.getAldea().trim());

        ninjaRepository.guardar(ninja);
    }

    public List<Ninja> listarTodos() throws SQLException {
        return ninjaRepository.listarTodos();
    }

    public Ninja buscarPorId(int idNinja) throws SQLException {
        if (idNinja <= 0) {
            throw new IllegalArgumentException("ID de ninja no válido.");
        }
        return ninjaRepository.buscarPorId(idNinja);
    }

    public void eliminar(int idNinja) throws SQLException {
        if (idNinja <= 0) {
            throw new IllegalArgumentException("ID de ninja no válido.");
        }
        ninjaRepository.eliminar(idNinja);
    }
}
