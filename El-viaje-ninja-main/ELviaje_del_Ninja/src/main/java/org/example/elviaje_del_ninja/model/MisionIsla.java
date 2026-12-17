package org.example.elviaje_del_ninja.model;

public class MisionIsla extends Mision {

    private static final double BONO_POR_KM = 500.0;

    private double distanciaKm;

    public MisionIsla() {
        super();
    }

    public MisionIsla(String titulo, double recompensaBase, Ninja ninjaAsignado, double distanciaKm) {
        super(titulo, recompensaBase, ninjaAsignado);
        this.distanciaKm = distanciaKm;
    }

    public MisionIsla(int idMision, String titulo, double recompensaBase, String estado, Ninja ninjaAsignado, double distanciaKm) {
        super(idMision, titulo, recompensaBase, estado, ninjaAsignado);
        this.distanciaKm = distanciaKm;
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }

    public void setDistanciaKm(double distanciaKm) {
        this.distanciaKm = distanciaKm;
    }

    @Override
    public double calcularRecompensaNeta() {
        return this.recompensaBase + (this.distanciaKm * BONO_POR_KM);
    }

    @Override
    public String getTipo() {
        return "Isla";
    }

    @Override
    public String getDetalleEspecifico() {
        return String.format("%.1f km", distanciaKm);
    }
}
