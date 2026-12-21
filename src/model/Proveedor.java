package model;

public class Proveedor extends Persona {
    private String rubro;

    public Proveedor(String nombre, Rut rut, Direccion direccion, String rubro) {
        super(nombre, rut, direccion);
        this.rubro = rubro;
    }

    public String getRubro() { return rubro; }
    public void setRubro(String rubro) { this.rubro = rubro; }

    @Override
    public String mostrarDatos() {
        return "[Proveedor] " + super.toString() + " | Rubro: " + rubro;
    }
}