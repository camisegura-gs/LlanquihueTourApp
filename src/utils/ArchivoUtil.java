package utils;

import model.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Utilidad para leer archivos planos (.txt) de Llanquihue Tour
 * y convertirlos en objetos o registros estructurados.
 */
public class ArchivoUtil {

    private static final String SEPARADOR = ";";

    /**
     * Carga personas (Cliente, Empleado, Proveedor) desde un archivo .txt.
     * Formato esperado: TIPO;NOMBRE;RUT;CALLE;COMUNA;REGION;EXTRA
     */
    public static List<Registrable> cargarPersonas(String rutaArchivo) {
        List<Registrable> personas = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            int numeroLinea = 0;

            while ((linea = br.readLine()) != null) {
                numeroLinea++;
                linea = linea.trim();
                if (linea.isEmpty() || linea.startsWith("#")) {
                    continue;
                }

                String[] partes = linea.split(SEPARADOR);
                if (partes.length < 7) {
                    System.out.println("[Aviso] Línea " + numeroLinea + " ignorada en " + rutaArchivo + ": " + linea);
                    continue;
                }

                String tipo = partes[0].trim().toUpperCase();
                String nombre = partes[1].trim();
                String rutLimpio = partes[2].replace(".", "").trim();
                Direccion direccion = new Direccion(
                        partes[3].trim(),
                        partes[4].trim(),
                        partes[5].trim()
                );
                String extra = partes[6].trim();

                try {
                    Rut rut = new Rut(rutLimpio);
                    switch (tipo) {
                        case "CLIENTE":
                            personas.add(new Cliente(nombre, rut, direccion, extra));
                            break;
                        case "EMPLEADO":
                            personas.add(new Empleado(nombre, rut, direccion, extra));
                            break;
                        case "PROVEEDOR":
                            personas.add(new Proveedor(nombre, rut, direccion, extra));
                            break;
                        default:
                            System.out.println("[Aviso] Tipo de persona desconocido en línea " + numeroLinea + ": " + tipo);
                    }
                } catch (RutInvalidoException e) {
                    System.out.println("[Error RUT] Línea " + numeroLinea + " (" + nombre + "): " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("[Error I/O] No se pudo leer " + rutaArchivo + ": " + e.getMessage());
        }

        return personas;
    }

    /**
     * Carga y valida las líneas de resources/tours.txt.
     * Formato esperado: NOMBRE;COMUNA;TIPO;PRECIO;RUT_GUIA;NOMBRE_GUIA;DESCRIPCION
     */
    public static List<String[]> cargarTours(String rutaArchivo) {
        List<String[]> tours = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            int numeroLinea = 0;

            while ((linea = br.readLine()) != null) {
                numeroLinea++;
                linea = linea.trim();
                if (linea.isEmpty() || linea.startsWith("#")) {
                    continue;
                }

                String[] partes = linea.split(SEPARADOR);
                if (partes.length < 7) {
                    System.out.println("[Aviso] Línea " + numeroLinea + " ignorada en " + rutaArchivo + ": " + linea);
                    continue;
                }

                String nombreTour = partes[0].trim();
                String comuna = partes[1].trim();
                String tipo = partes[2].trim();
                String precioTexto = partes[3].trim();
                String rutLimpio = partes[4].replace(".", "").trim();
                String guia = partes[5].trim();
                String descripcion = partes[6].trim();

                try {
                    int precio = Integer.parseInt(precioTexto);
                    if (precio < 0) {
                        System.out.println("[Aviso] Precio negativo en línea " + numeroLinea + " (" + nombreTour + ")");
                        continue;
                    }

                    new Rut(rutLimpio); // Valida formato y DV del guía/encargado

                    tours.add(new String[]{
                            nombreTour,
                            comuna,
                            tipo,
                            String.valueOf(precio),
                            rutLimpio,
                            guia,
                            descripcion
                    });
                } catch (NumberFormatException e) {
                    System.out.println("[Error Precio] Línea " + numeroLinea + " (" + nombreTour + "): " + precioTexto);
                } catch (RutInvalidoException e) {
                    System.out.println("[Error RUT] Línea " + numeroLinea + " (" + nombreTour + "): " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("[Error I/O] No se pudo leer " + rutaArchivo + ": " + e.getMessage());
        }

        return tours;
    }
}