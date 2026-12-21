package data;

import model.*;
import utils.ArchivoUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Administra las entidades de Llanquihue Tour usando colecciones dinámicas.
 */
public class GestorAgencia {
    private final List<Registrable> registros = new ArrayList<>();
    private final Map<String, Registrable> indicePorRut = new HashMap<>();

    public void cargarDesdeArchivo(String rutaPersonas) {
        List<Registrable> cargadas = ArchivoUtil.cargarPersonas(rutaPersonas);
        for (Registrable r : cargadas) {
            agregarRegistro(r);
        }
    }

    public void agregarRegistro(Registrable entidad) {
        if (entidad == null) return;
        registros.add(entidad);
        if (entidad instanceof Persona persona && persona.getRut() != null) {
            indicePorRut.put(persona.getRut().getNumero(), entidad);
        }
    }

    public List<Registrable> getRegistros() {
        return registros;
    }

    // Sobrecarga 1: buscar por RUT exacto (O(1) con HashMap)
    public Registrable buscar(String rut) {
        if (rut == null) return null;
        return indicePorRut.get(rut.trim().toUpperCase());
    }

    // Sobrecarga 2: filtrar por tipo de Persona (Cliente, Empleado, Proveedor)
    public List<Registrable> buscar(Class<? extends Persona> tipoClase) {
        List<Registrable> filtrados = new ArrayList<>();
        for (Registrable r : registros) {
            if (tipoClase.isInstance(r)) {
                filtrados.add(r);
            }
        }
        return filtrados;
    }

    public void mostrarResumenPolimorfico() {
        int clientes = 0, empleados = 0, proveedores = 0;

        for (Registrable r : registros) {
            System.out.println(r.mostrarDatos());
            if (r instanceof Cliente) {
                clientes++;
            } else if (r instanceof Empleado) {
                empleados++;
            } else if (r instanceof Proveedor) {
                proveedores++;
            }
        }

        System.out.println("--- Totales -> Clientes: " + clientes
                + " | Empleados: " + empleados
                + " | Proveedores: " + proveedores + " ---");
    }
}