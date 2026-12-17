package org.example.elviaje_del_ninja.model;

public class Ninja {

    private int idNinja;
    private String nombre;
    private String rango;
    private String aldea;
    private double presupuesto;

    public Ninja() {
    }

    public Ninja(String nombre, String rango, String aldea, double presupuesto) {
        this.nombre = nombre;
        this.rango = rango;
        this.aldea = aldea;
        this.presupuesto = presupuesto;
    }

    public Ninja(int idNinja, String nombre, String rango, String aldea, double presupuesto) {
        this.idNinja = idNinja;
        this.nombre = nombre;
        this.rango = rango;
        this.aldea = aldea;
        this.presupuesto = presupuesto;
    }

    public int getIdNinja() {
        return idNinja;
    }

    public void setIdNinja(int idNinja) {
        this.idNinja = idNinja;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRango() {
        return rango;
    }

    public void setRango(String rango) {
        this.rango = rango;
    }

    public String getAldea() {
        return aldea;
    }

    public void setAldea(String aldea) {
        this.aldea = aldea;
    }

    public double getPresupuesto() {
        return presupuesto;
    }

    public void setPresupuesto(double presupuesto) {
        this.presupuesto = presupuesto;
    }

    @Override
    public String toString() {
        return nombre + " (" + rango + " - $" + String.format("%,.0f", presupuesto) + ")";
    }
}
