package model;

public class ColaboradorExterno extends RecursoAgencia {
    private String empresa;
    private String especialidad;

    public ColaboradorExterno(String id, String nombre, String empresa, String especialidad) {
        super(id, nombre);
        this.empresa = empresa;
        this.especialidad = especialidad;
    }

    public String getEmpresa() {
        return empresa;
    }

    @Override
    public String mostrarResumen() {
        return "[COLABORADOR] ID: " + id + " | Contacto: " + nombre +
                " | Empresa: " + empresa + " | Servicio: " + especialidad;
    }
}