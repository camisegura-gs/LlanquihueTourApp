package model;

public class PaseoLacustre extends ServicioTuristico {
    private String tipoEmbarcacion;

    public PaseoLacustre(String nombre, int duracionHoras, String tipoEmbarcacion) {
        super(nombre, duracionHoras);
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    public String getTipoEmbarcacion() { return tipoEmbarcacion; }
    public void setTipoEmbarcacion(String tipoEmbarcacion) { this.tipoEmbarcacion = tipoEmbarcacion; }

    // Sobrescritura de mostrarInformacion() (Semana 7)
    @Override
    public void mostrarInformacion() {
        System.out.println("[Paseo Lacustre] Servicio: " + getNombre()
                + " | Duración: " + getDuracionHoras() + " horas"
                + " | Embarcación: " + tipoEmbarcacion);
    }

    @Override
    public String toString() {
        return "[Paseo Lacustre] " + super.toString() + " | Embarcación: " + tipoEmbarcacion;
    }
}