package org.example.elviaje_del_ninja.service;

import org.example.elviaje_del_ninja.model.Mision;
import org.example.elviaje_del_ninja.model.MisionAldea;
import org.example.elviaje_del_ninja.model.MisionIsla;
import org.example.elviaje_del_ninja.model.Ninja;
import org.example.elviaje_del_ninja.repository.MisionRepository;
import org.example.elviaje_del_ninja.repository.NinjaRepository;

import java.sql.SQLException;
import java.util.List;

public class MisionService {

    private final MisionRepository misionRepository;
    private final NinjaRepository ninjaRepository;

    public MisionService() {
        this.misionRepository = new MisionRepository();
        this.ninjaRepository = new NinjaRepository();
    }

    public MisionService(MisionRepository misionRepository, NinjaRepository ninjaRepository) {
        this.misionRepository = misionRepository;
        this.ninjaRepository = ninjaRepository;
    }

    public void registrarMision(Mision mision) throws SQLException {
        if (mision == null) {
            throw new IllegalArgumentException("La misión no puede ser nula.");
        }
        if (mision.getTitulo() == null || mision.getTitulo().isBlank()) {
            throw new IllegalArgumentException("El título es obligatorio.");
        }
        if (mision.getRecompensaBase() <= 0) {
            throw new IllegalArgumentException("La recompensa base debe ser mayor a 0.");
        }
        if (mision.getNinjaAsignado() == null) {
            throw new IllegalArgumentException("Debes seleccionar un ninja.");
        }

        if (mision instanceof MisionAldea misionAldea) {
            if (misionAldea.getAldeaDestino() == null || misionAldea.getAldeaDestino().isBlank()) {
                throw new IllegalArgumentException("La aldea destino es obligatoria.");
            }
            misionAldea.setAldeaDestino(misionAldea.getAldeaDestino().trim());
        } else if (mision instanceof MisionIsla misionIsla) {
            if (misionIsla.getDistanciaKm() <= 0) {
                throw new IllegalArgumentException("La distancia debe ser mayor a 0.");
            }
        } else {
            throw new IllegalArgumentException("Tipo de misión no válido.");
        }

        Ninja ninjaBD = ninjaRepository.buscarPorId(mision.getNinjaAsignado().getIdNinja());
        if (ninjaBD == null) {
            throw new IllegalArgumentException("El ninja seleccionado no existe.");
        }

        double recompensaNeta = mision.calcularRecompensaNeta();
        if (ninjaBD.getPresupuesto() < recompensaNeta) {
            throw new IllegalArgumentException(
                    String.format("Presupuesto insuficiente ($%,.0f disponible, se requieren $%,.0f).",
                            ninjaBD.getPresupuesto(), recompensaNeta)
            );
        }

        mision.setTitulo(mision.getTitulo().trim());
        mision.setEstado(Mision.ESTADO_PENDIENTE);
        mision.setNinjaAsignado(ninjaBD);

        //adicional pedido por el profesor
        int cantidad = 0;

        for (Mision m : misionRepository.listarTodas()) {
            if (m.getTipo().equals(mision.getTipo())
                    && !m.getEstado().equals("Completada")) {
                cantidad++;
            }
        }

        if (cantidad >= 3) {
            throw new IllegalArgumentException(
                    "Máximo de 3 misiones activas por tipo."
            );
        }

        misionRepository.guardar(mision);
    }
    //

    public List<Mision> listarTodas() throws SQLException {
        return misionRepository.listarTodas();
    }

    public Mision buscarPorId(int idMision) throws SQLException {
        if (idMision <= 0) {
            throw new IllegalArgumentException("ID de misión no válido.");
        }
        return misionRepository.buscarPorId(idMision);
    }

    public void avanzarEstado(Mision mision) throws SQLException {
        if (mision == null) {
            throw new IllegalArgumentException("Selecciona una misión.");
        }
        if (Mision.ESTADO_COMPLETADA.equalsIgnoreCase(mision.getEstado())) {
            throw new IllegalStateException("La misión ya está completada.");
        }

        mision.avanzarEstado();
        misionRepository.actualizarEstado(mision.getIdMision(), mision.getEstado());
    }

    public void eliminarMision(Mision mision) throws SQLException {
        if (mision == null) {
            throw new IllegalArgumentException("Selecciona una misión.");
        }

        misionRepository.eliminar(mision.getIdMision());
    }
}
