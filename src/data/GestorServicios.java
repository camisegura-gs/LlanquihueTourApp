package data;

// Importamos las clases del paquete model porque están en otro paquete
import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;

public class GestorServicios {

    public void mostrarServiciosDePrueba() {
        // 2 objetos de RutaGastronomica
        RutaGastronomica ruta1 = new RutaGastronomica("Sabores del Sur", 4, 5);
        RutaGastronomica ruta2 = new RutaGastronomica("Ruta del Kuchen y Café", 3, 4);

        // 2 objetos de PaseoLacustre
        PaseoLacustre paseo1 = new PaseoLacustre("Navegación Lago Llanquihue", 2, "Catamarán");
        PaseoLacustre paseo2 = new PaseoLacustre("Travesía Todos los Santos", 3, "Lancha a motor");

        // 2 objetos de ExcursionCultural
        ExcursionCultural excursion1 = new ExcursionCultural("Historia de Colonos Alemanes", 5, "Museo Colonial Alemán de Frutillar");
        ExcursionCultural excursion2 = new ExcursionCultural("Patrimonio de Puerto Octay", 4, "Iglesia San Agustín");

        // Imprimimos todos los servicios (llama automáticamente a toString())
        System.out.println("=== CATÁLOGO DE SERVICIOS LLANQUIHUE TOUR ===");
        System.out.println(ruta1);
        System.out.println(ruta2);
        System.out.println(paseo1);
        System.out.println(paseo2);
        System.out.println(excursion1);
        System.out.println(excursion2);
    }
}