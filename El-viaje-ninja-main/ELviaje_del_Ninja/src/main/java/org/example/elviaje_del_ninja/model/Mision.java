package org.example.elviaje_del_ninja.model;

public abstract class Mision implements CalculoRecompensa {

    public static final String ESTADO_PENDIENTE = "Pendiente";
    public static final String ESTADO_EN_CURSO = "En curso";
    public static final String ESTADO_COMPLETADA = "Completada";

    protected int idMision;
    protected String titulo;
    protected double recompensaBase;
    protected String estado;
    protected Ninja ninjaAsignado;

    public Mision() {
        this.estado = ESTADO_PENDIENTE;
    }

    public Mision(String titulo, double recompensaBase, Ninja ninjaAsignado) {
        this.titulo = titulo;
        this.recompensaBase = recompensaBase;
        this.estado = ESTADO_PENDIENTE;
        this.ninjaAsignado = ninjaAsignado;
    }

    public Mision(int idMision, String titulo, double recompensaBase, String estado, Ninja ninjaAsignado) {
        this.idMision = idMision;
        this.titulo = titulo;
        this.recompensaBase = recompensaBase;
        this.estado = (estado != null && !estado.isBlank()) ? estado : ESTADO_PENDIENTE;
        this.ninjaAsignado = ninjaAsignado;
    }

    public abstract String getTipo();

    public abstract String getDetalleEspecifico();

    public void avanzarEstado() {
        if (ESTADO_PENDIENTE.equalsIgnoreCase(this.estado)) {
            this.estado = ESTADO_EN_CURSO;
        } else if (ESTADO_EN_CURSO.equalsIgnoreCase(this.estado)) {
            this.estado = ESTADO_COMPLETADA;
        } else if (ESTADO_COMPLETADA.equalsIgnoreCase(this.estado)) {
            throw new IllegalStateException("La misión ya está completada.");
        } else {
            throw new IllegalStateException("Estado de misión no válido: " + this.estado);
        }
    }

    public int getIdMision() {
        return idMision;
    }

    public void setIdMision(int idMision) {
        this.idMision = idMision;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public double getRecompensaBase() {
        return recompensaBase;
    }

    public void setRecompensaBase(double recompensaBase) {
        this.recompensaBase = recompensaBase;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Ninja getNinjaAsignado() {
        return ninjaAsignado;
    }

    public void setNinjaAsignado(Ninja ninjaAsignado) {
        this.ninjaAsignado = ninjaAsignado;
    }
}
