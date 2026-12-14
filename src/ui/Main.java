package ui;

import data.GestorDatos;
import data.GestorEntidades;
import data.GestorServicios;
import model.ColaboradorExterno;
import model.GuiaTuristico;
import model.ServicioTuristico;
import model.Tour;
import model.Vehiculo;

import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.awt.Dimension;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase principal que ejecuta la aplicación LlanquihueTourApp desde consola e interfaz gráfica.
 */
public class Main {
    public static void main(String[] args) {
        GestorDatos gestor = new GestorDatos();
        String ruta = "resources/tours.txt";

        // 1. Cargar datos desde el archivo hacia el ArrayList
        ArrayList<Tour> catalogo = gestor.cargarTours(ruta);

        System.out.println("======================================================================================================");
        System.out.println("                       1. RECORRIDO TOTAL - CATÁLOGO LLANQUIHUE TOUR");
        System.out.println("======================================================================================================");

        if (catalogo.isEmpty()) {
            System.out.println("No se pudieron cargar los tours. Revisa la ruta o el contenido de " + ruta);
        } else {
            for (Tour t : catalogo) {
                System.out.println(t);
            }
        }

        // 2. Filtrado por condición: tours gastronómicos
        System.out.println("\n======================================================================================================");
        System.out.println("                    2. FILTRADO POR CONDICIÓN: TOURS GASTRONÓMICOS");
        System.out.println("======================================================================================================");

        int encontradosGastronomicos = 0;
        for (Tour t : catalogo) {
            String tipoNormalizado = t.getTipo().toLowerCase().replace("ó", "o");
            if (tipoNormalizado.contains("gastronomico")) {
                System.out.println(t);
                encontradosGastronomicos++;
            }
        }
        if (encontradosGastronomicos == 0) {
            System.out.println("No se encontraron tours gastronómicos en el catálogo.");
        }

        // 3. Búsqueda / filtrado adicional por ubicación (usando método de GestorDatos)
        System.out.println("\n======================================================================================================");
        System.out.println("                 3. BÚSQUEDA POR UBICACIÓN: PUERTO VARAS");
        System.out.println("======================================================================================================");

        ArrayList<Tour> toursPuertoVaras = gestor.buscarPorUbicacion(catalogo, "Puerto Varas");
        if (toursPuertoVaras.isEmpty()) {
            System.out.println("No se encontraron tours en Puerto Varas.");
        } else {
            for (Tour t : toursPuertoVaras) {
                System.out.println(t);
            }
        }

        // 4. Prueba de polimorfismo y colecciones genéricas (Semana 7)
        System.out.println("\n======================================================================================================");
        System.out.println("                 4. SERVICIOS TURÍSTICOS (POLIMORFISMO Y COLECCIONES)");
        System.out.println("======================================================================================================");

        GestorServicios gestorServicios = new GestorServicios();
        gestorServicios.mostrarServiciosPolimorficos();

        System.out.println("\n--- Verificación desde Main usando getServicios() ---");
        List<ServicioTuristico> listaServicios = gestorServicios.getServicios();
        for (ServicioTuristico servicio : listaServicios) {
            servicio.mostrarInformacion();
        }

        // 5. Gestión de Entidades con Interfaces, instanceof y GUI (Semana 8)
        System.out.println("\n======================================================================================================");
        System.out.println("                 5. GESTIÓN DE ENTIDADES - INTERFAZ GRÁFICA (SEMANA 8)");
        System.out.println("======================================================================================================");

        GestorEntidades gestorEntidades = new GestorEntidades();
        String[] opciones = {
                "Registrar Guía",
                "Registrar Vehículo",
                "Registrar Colaborador",
                "Ver Resumen",
                "Salir"
        };

        int opcion;
        do {
            opcion = JOptionPane.showOptionDialog(
                    null,
                    "Llanquihue Tour - Gestión Operativa\nSelecciona una acción:",
                    "Sistema Llanquihue Tour (Semana 8)",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );

            try {
                switch (opcion) {
                    case 0 -> {
                        String id = JOptionPane.showInputDialog(null, "ID del Guía (ej. G-02):");
                        if (id == null) break;
                        String nombre = JOptionPane.showInputDialog(null, "Nombre del Guía:");
                        if (nombre == null) break;
                        String idioma = JOptionPane.showInputDialog(null, "Idioma(s):");
                        if (idioma == null) break;
                        String expTexto = JOptionPane.showInputDialog(null, "Años de experiencia:");
                        if (expTexto == null) break;

                        int experiencia = Integer.parseInt(expTexto.trim());
                        gestorEntidades.agregarEntidad(new GuiaTuristico(id.trim(), nombre.trim(), idioma.trim(), experiencia));
                        JOptionPane.showMessageDialog(null, "Guía registrado correctamente.");
                    }
                    case 1 -> {
                        String id = JOptionPane.showInputDialog(null, "ID del Vehículo (ej. V-02):");
                        if (id == null) break;
                        String modelo = JOptionPane.showInputDialog(null, "Modelo del Vehículo:");
                        if (modelo == null) break;
                        String patente = JOptionPane.showInputDialog(null, "Patente:");
                        if (patente == null) break;
                        String capTexto = JOptionPane.showInputDialog(null, "Capacidad de pasajeros:");
                        if (capTexto == null) break;

                        int capacidad = Integer.parseInt(capTexto.trim());
                        gestorEntidades.agregarEntidad(new Vehiculo(id.trim(), modelo.trim(), patente.trim(), capacidad));
                        JOptionPane.showMessageDialog(null, "Vehículo registrado correctamente.");
                    }
                    case 2 -> {
                        String id = JOptionPane.showInputDialog(null, "ID del Colaborador (ej. C-02):");
                        if (id == null) break;
                        String nombre = JOptionPane.showInputDialog(null, "Nombre de contacto:");
                        if (nombre == null) break;
                        String empresa = JOptionPane.showInputDialog(null, "Empresa externa:");
                        if (empresa == null) break;
                        String especialidad = JOptionPane.showInputDialog(null, "Especialidad / Servicio:");
                        if (especialidad == null) break;

                        gestorEntidades.agregarEntidad(new ColaboradorExterno(id.trim(), nombre.trim(), empresa.trim(), especialidad.trim()));
                        JOptionPane.showMessageDialog(null, "Colaborador registrado correctamente.");
                    }
                    case 3 -> {
                        String resumen = gestorEntidades.generarReporteConValidacion();
                        System.out.println(resumen);

                        JTextArea areaTexto = new JTextArea(resumen);
                        areaTexto.setEditable(false);
                        JScrollPane scroll = new JScrollPane(areaTexto);
                        scroll.setPreferredSize(new Dimension(520, 320));

                        JOptionPane.showMessageDialog(null, scroll, "Resumen de Entidades", JOptionPane.INFORMATION_MESSAGE);
                    }
                    default -> opcion = 4;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(
                        null,
                        "Debes ingresar un número entero válido en experiencia o capacidad.",
                        "Dato inválido",
                        JOptionPane.WARNING_MESSAGE
                );
            }
        } while (opcion != 4);
    }
}