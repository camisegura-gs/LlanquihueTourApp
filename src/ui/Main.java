package ui;

import data.GestorDatos;
import data.GestorEntidades;
import data.GestorServicios;
import model.Cliente;
import model.ColaboradorExterno;
import model.Direccion;
import model.Empleado;
import model.GuiaTuristico;
import model.Proveedor;
import model.Registrable;
import model.Rut;
import model.ServicioTuristico;
import model.Tour;
import model.Vehiculo;
import utils.ArchivoUtil;
import utils.RutInvalidoException;

import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.awt.Dimension;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {

    private static final String RUTA_TOURS = "resources/tours.txt";
    private static final String RUTA_PERSONAS = "resources/personas.txt";

    public static void main(String[] args) {
        GestorDatos gestor = new GestorDatos();
        ArrayList<Tour> catalogo = gestor.cargarTours(RUTA_TOURS);

        System.out.println("=== 1. CATÁLOGO LLANQUIHUE TOUR ===");
        if (catalogo.isEmpty()) {
            System.out.println("Sin tours cargados desde " + RUTA_TOURS);
        } else {
            for (Tour t : catalogo) {
                System.out.println(t);
            }
        }

        System.out.println("\n=== 2. FILTRO GASTRONÓMICO ===");
        for (Tour t : catalogo) {
            String tipo = t.getTipo().toLowerCase().replace("ó", "o");
            if (tipo.contains("gastronomico")) {
                System.out.println(t);
            }
        }

        System.out.println("\n=== 3. BÚSQUEDA PUERTO VARAS ===");
        for (Tour t : gestor.buscarPorUbicacion(catalogo, "Puerto Varas")) {
            System.out.println(t);
        }

        System.out.println("\n=== 4. SERVICIOS TURÍSTICOS ===");
        GestorServicios gestorServicios = new GestorServicios();
        gestorServicios.mostrarServiciosPolimorficos();
        List<ServicioTuristico> servicios = gestorServicios.getServicios();
        for (ServicioTuristico s : servicios) {
            s.mostrarInformacion();
        }

        // Carga EFT (personas.txt) + índice HashMap por RUT
        List<Registrable> personas = ArchivoUtil.cargarPersonas(RUTA_PERSONAS);
        Map<String, Registrable> indicePorRut = new HashMap<>();
        for (Registrable r : personas) {
            if (r instanceof Cliente c && c.getRut() != null) {
                indicePorRut.put(c.getRut().getNumero(), r);
            } else if (r instanceof Empleado e && e.getRut() != null) {
                indicePorRut.put(e.getRut().getNumero(), r);
            } else if (r instanceof Proveedor p && p.getRut() != null) {
                indicePorRut.put(p.getRut().getNumero(), r);
            }
        }

        GestorEntidades gestorEntidades = new GestorEntidades();
        String[] opciones = {
                "Registrar Guía",
                "Registrar Vehículo",
                "Registrar Colaborador",
                "Registrar Persona (RUT)",
                "Buscar por RUT",
                "Ver Resumen",
                "Salir"
        };

        int opcion;
        do {
            opcion = JOptionPane.showOptionDialog(
                    null,
                    "Llanquihue Tour - Gestión Operativa\nSelecciona una acción:",
                    "Sistema Llanquihue Tour - EFT",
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

                        gestorEntidades.agregarEntidad(
                                new GuiaTuristico(id.trim(), nombre.trim(), idioma.trim(), Integer.parseInt(expTexto.trim()))
                        );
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

                        gestorEntidades.agregarEntidad(
                                new Vehiculo(id.trim(), modelo.trim(), patente.trim(), Integer.parseInt(capTexto.trim()))
                        );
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

                        gestorEntidades.agregarEntidad(
                                new ColaboradorExterno(id.trim(), nombre.trim(), empresa.trim(), especialidad.trim())
                        );
                        JOptionPane.showMessageDialog(null, "Colaborador registrado correctamente.");
                    }
                    case 3 -> {
                        String[] roles = {"Cliente", "Empleado", "Proveedor"};
                        String rol = (String) JOptionPane.showInputDialog(
                                null, "Tipo de persona:", "Registro EFT",
                                JOptionPane.QUESTION_MESSAGE, null, roles, roles[0]
                        );
                        if (rol == null) break;

                        String nombre = JOptionPane.showInputDialog(null, "Nombre completo:");
                        if (nombre == null) break;
                        String rutTexto = JOptionPane.showInputDialog(null, "RUT (ej. 18.456.789-K):");
                        if (rutTexto == null) break;
                        String calle = JOptionPane.showInputDialog(null, "Calle:");
                        if (calle == null) break;
                        String comuna = JOptionPane.showInputDialog(null, "Comuna:");
                        if (comuna == null) break;
                        String region = JOptionPane.showInputDialog(null, "Región:");
                        if (region == null) break;
                        String extra = JOptionPane.showInputDialog(
                                null,
                                rol.equals("Cliente") ? "Correo:" : rol.equals("Empleado") ? "Cargo:" : "Rubro:"
                        );
                        if (extra == null) break;

                        Rut rut = new Rut(rutTexto.replace(".", "").trim());
                        Direccion dir = new Direccion(calle.trim(), comuna.trim(), region.trim());

                        Registrable persona = switch (rol) {
                            case "Empleado" -> new Empleado(nombre.trim(), rut, dir, extra.trim());
                            case "Proveedor" -> new Proveedor(nombre.trim(), rut, dir, extra.trim());
                            default -> new Cliente(nombre.trim(), rut, dir, extra.trim());
                        };

                        persona.registrar();
                        personas.add(persona);
                        indicePorRut.put(rut.getNumero(), persona);
                        JOptionPane.showMessageDialog(null, rol + " registrado correctamente.");
                    }
                    case 4 -> {
                        String rutConsulta = JOptionPane.showInputDialog(null, "RUT a buscar:");
                        if (rutConsulta == null) break;

                        Registrable encontrada = indicePorRut.get(rutConsulta.replace(".", "").trim().toUpperCase());
                        JOptionPane.showMessageDialog(
                                null,
                                encontrada != null ? encontrada.mostrarDatos() : "No se encontró ese RUT.",
                                "Búsqueda por RUT",
                                JOptionPane.INFORMATION_MESSAGE
                        );
                    }
                    case 5 -> {
                        StringBuilder sb = new StringBuilder();
                        sb.append("=== ENTIDADES OPERATIVAS ===\n");
                        sb.append(gestorEntidades.generarReporteConValidacion()).append("\n\n");
                        sb.append("=== PERSONAS (EFT) ===\n");
                        for (Registrable r : personas) {
                            sb.append(r.mostrarDatos()).append("\n");
                        }

                        JTextArea area = new JTextArea(sb.toString());
                        area.setEditable(false);
                        JScrollPane scroll = new JScrollPane(area);
                        scroll.setPreferredSize(new Dimension(560, 360));
                        JOptionPane.showMessageDialog(null, scroll, "Resumen EFT", JOptionPane.INFORMATION_MESSAGE);
                    }
                    default -> opcion = 6;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Ingresa un número entero válido.", "Dato inválido", JOptionPane.WARNING_MESSAGE);
            } catch (RutInvalidoException e) {
                JOptionPane.showMessageDialog(null, e.getMessage(), "RUT inválido", JOptionPane.ERROR_MESSAGE);
            }
        } while (opcion != 6);
    }
}