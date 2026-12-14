package model;

public class GuiaTuristico extends RecursoAgencia {
    private String idioma;
    private int aniosExperiencia;

    public GuiaTuristico(String id, String nombre, String idioma, int aniosExperiencia) {
        super(id, nombre);
        this.idioma = idioma;
        this.aniosExperiencia = aniosExperiencia;
    }

    public String getIdioma() {
        return idioma;
    }

    @Override
    public String mostrarResumen() {
        return "[GUÍA] ID: " + id + " | Nombre: " + nombre +
                " | Idioma: " + idioma + " | Exp: " + aniosExperiencia + " años";
    }
}