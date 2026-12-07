package model;

public class RutaGastronomica extends ServicioTuristico {
    // Atributo específico
    private int numeroDeParadas;

    // Constructor
    public RutaGastronomica(String nombre, int duracionHoras, int numeroDeParadas) {
        super(nombre, duracionHoras); // Llama al constructor del padre
        this.numeroDeParadas = numeroDeParadas;
    }

    // Getter y Setter propio
    public int getNumeroDeParadas() {
        return numeroDeParadas;
    }

    public void setNumeroDeParadas(int numeroDeParadas) {
        this.numeroDeParadas = numeroDeParadas;
    }

    // Sobrescritura de mostrarInformacion() (Semana 7)
    @Override
    public void mostrarInformacion() {
        System.out.println("[Ruta Gastronómica] Servicio: " + getNombre()
                + " | Duración: " + getDuracionHoras() + " horas"
                + " | Paradas: " + numeroDeParadas);
    }

    // Sobrescritura de toString()
    @Override
    public String toString() {
        return "[Ruta Gastronómica] " + super.toString() + " | Paradas: " + numeroDeParadas;
    }
}