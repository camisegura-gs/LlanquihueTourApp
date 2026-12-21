package model;

public interface Registrable {
    String mostrarResumen();

    default void registrar() {
        System.out.println("Registrando entidad: " + mostrarResumen());
    }

    default String mostrarDatos() {
        return mostrarResumen();
    }
}