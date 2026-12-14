package data;

import model.ColaboradorExterno;
import model.GuiaTuristico;
import model.Registrable;
import model.Vehiculo;
import java.util.ArrayList;

public class GestorEntidades {
    private ArrayList<Registrable> entidades;

    public GestorEntidades() {
        this.entidades = new ArrayList<>();
        cargarDatosIniciales();
    }

    private void cargarDatosIniciales() {
        entidades.add(new GuiaTuristico("G-01", "Camila Segura", "Español / Inglés", 4));
        entidades.add(new Vehiculo("V-01", "Mercedes Sprinter", "LHTR-88", 15));
        entidades.add(new ColaboradorExterno("C-01", "Carlos Muñoz", "Volcán Osorno Rafting", "Turismo Aventura"));
    }

    public void agregarEntidad(Registrable entidad) {
        if (entidad != null) {
            entidades.add(entidad);
        }
    }

    public String generarReporteConValidacion() {
        if (entidades.isEmpty()) {
            return "No hay entidades registradas actualmente.";
        }

        StringBuilder sb = new StringBuilder("=== RESUMEN DE ENTIDADES - LLANQUIHUE TOUR ===\n\n");

        for (Registrable entidad : entidades) {
            // Llamada polimórfica al método definido en la interfaz Registrable
            sb.append(entidad.mostrarResumen()).append("\n");

            // Validación de tipo en tiempo de ejecución con instanceof
            if (entidad instanceof GuiaTuristico guia) {
                sb.append("   -> Validación operativa: Revisar disponibilidad de idioma ")
                        .append(guia.getIdioma()).append(".\n\n");
            } else if (entidad instanceof Vehiculo vehiculo) {
                sb.append("   -> Validación operativa: Control de ruta para ")
                        .append(vehiculo.getCapacidadPasajeros()).append(" pasajeros.\n\n");
            } else if (entidad instanceof ColaboradorExterno colaborador) {
                sb.append("   -> Validación operativa: Verificar acuerdo activo con ")
                        .append(colaborador.getEmpresa()).append(".\n\n");
            }
        }

        return sb.toString();
    }
}