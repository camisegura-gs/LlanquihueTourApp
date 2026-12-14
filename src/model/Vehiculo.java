package model;

public class Vehiculo extends RecursoAgencia {
    private String patente;
    private int capacidadPasajeros;

    public Vehiculo(String id, String nombre, String patente, int capacidadPasajeros) {
        super(id, nombre);
        this.patente = patente;
        this.capacidadPasajeros = capacidadPasajeros;
    }

    public int getCapacidadPasajeros() {
        return capacidadPasajeros;
    }

    @Override
    public String mostrarResumen() {
        return "[VEHÍCULO] ID: " + id + " | Modelo: " + nombre +
                " | Patente: " + patente + " | Capacidad: " + capacidadPasajeros + " pax";
    }
}