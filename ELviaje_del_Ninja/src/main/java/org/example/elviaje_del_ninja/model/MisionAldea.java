package org.example.elviaje_del_ninja.model;

public class MisionAldea extends Mision {

    private String aldeaDestino;

    public MisionAldea() {
        super();
    }

    public MisionAldea(String titulo, double recompensaBase, Ninja ninjaAsignado, String aldeaDestino) {
        super(titulo, recompensaBase, ninjaAsignado);
        this.aldeaDestino = aldeaDestino;
    }

    public MisionAldea(int idMision, String titulo, double recompensaBase, String estado, Ninja ninjaAsignado, String aldeaDestino) {
        super(idMision, titulo, recompensaBase, estado, ninjaAsignado);
        this.aldeaDestino = aldeaDestino;
    }

    public String getAldeaDestino() {
        return aldeaDestino;
    }

    public void setAldeaDestino(String aldeaDestino) {
        this.aldeaDestino = aldeaDestino;
    }

    @Override
    public double calcularRecompensaNeta() {
        return this.recompensaBase * 0.90;
    }

    @Override
    public String getTipo() {
        return "Aldea";
    }

    @Override
    public String getDetalleEspecifico() {
        return "Aldea: " + aldeaDestino;
    }
}
