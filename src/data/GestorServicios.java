package data;

import java.util.ArrayList;
import java.util.List;
import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;
import model.ServicioTuristico;

public class GestorServicios {

    // Paso 2: Colección polimórfica de tipo List<ServicioTuristico>
    private List<ServicioTuristico> servicios;

    // Constructor: inicializa la lista y carga los servicios
    public GestorServicios() {
        this.servicios = new ArrayList<>();
        cargarServicios();
    }

    // Carga de al menos 5 objetos combinando las distintas subclases
    public void cargarServicios() {
        // 2 objetos de RutaGastronomica
        servicios.add(new RutaGastronomica("Sabores del Sur", 4, 5));
        servicios.add(new RutaGastronomica("Ruta del Kuchen y Café", 3, 4));

        // 2 objetos de PaseoLacustre
        servicios.add(new PaseoLacustre("Navegación Lago Llanquihue", 2, "Catamarán"));
        servicios.add(new PaseoLacustre("Travesía Todos los Santos", 3, "Lancha a motor"));

        // 2 objetos de ExcursionCultural
        servicios.add(new ExcursionCultural("Historia de Colonos Alemanes", 5, "Museo Colonial Alemán de Frutillar"));
        servicios.add(new ExcursionCultural("Patrimonio de Puerto Octay", 4, "Iglesia San Agustín"));
    }

    // Getter para retornar la lista (útil si se desea recorrer desde Main)
    public List<ServicioTuristico> getServicios() {
        return servicios;
    }

    // Paso 3: Recorre y muestra los objetos aplicando polimorfismo (sin instanceof)
    public void mostrarServiciosPolimorficos() {
        System.out.println("=== CATÁLOGO DE SERVICIOS LLANQUIHUE TOUR ===");
        for (ServicioTuristico servicio : servicios) {
            servicio.mostrarInformacion();
        }
    }
}