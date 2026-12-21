# LlanquihueTourApp

Prototipo de software modular desarrollado en Java para la **Evaluación Final Transversal (EFT)** de *Desarrollo Orientado a Objetos I* (Duoc UC Online), orientado a digitalizar operaciones clave de la agencia de turismo **Llanquihue Tour** (Región de Los Lagos).

## Descripción General

El sistema modela entidades del dominio turístico aplicando principios de Programación Orientada a Objetos (encapsulamiento, composición, herencia, polimorfismo, interfaces y manejo de excepciones), carga datos desde archivos planos `.txt` en `resources/`, gestiona colecciones (`ArrayList`, `List` y `HashMap`) y combina salida por consola con una interfaz gráfica básica (`JOptionPane`)[cite: 1, 3, 7].

## Estructura del Proyecto y Clases Principales

```text
LlanquihueTourApp/
├── resources/
│   ├── tours.txt
│   └── personas.txt
└── src/
    ├── model/
    │   ├── Registrable.java          # Interfaz con contrato común (registrar, mostrarDatos, mostrarResumen)
    │   ├── Persona.java              # Clase base con composición (Rut, Direccion)
    │   ├── Cliente.java              # Subclase de Persona
    │   ├── Empleado.java             # Subclase de Persona
    │   ├── Proveedor.java            # Subclase de Persona
    │   ├── Rut.java                  # Validación de formato y encapsulamiento del RUT
    │   ├── Direccion.java            # Objeto de composición (calle, comuna, región)
    │   ├── RecursoAgencia.java       # Base para recursos operativos
    │   ├── Guia.java                 # Entidad/modelo de guía turístico
    │   ├── GuiaTuristico.java        # Recurso/entidad operativa
    │   ├── Vehiculo.java             # Recurso/entidad operativa
    │   ├── ColaboradorExterno.java   # Recurso/entidad operativa
    │   ├── Tour.java                 # Representación de tours cargados desde tours.txt
    │   ├── ServicioTuristico.java    # Superclase de servicios turísticos
    │   ├── RutaGastronomica.java     # Subclase de ServicioTuristico
    │   ├── PaseoLacustre.java        # Subclase de ServicioTuristico
    │   └── ExcursionCultural.java    # Subclase de ServicioTuristico
    ├── data/
    │   ├── GestorDatos.java          # Carga y búsqueda del catálogo de tours
    │   ├── GestorServicios.java      # Colección polimórfica de servicios turísticos
    │   ├── GestorEntidades.java      # Gestión de entidades registrables e instanceof
    │   └── GestorAgencia.java        # Colecciones y búsqueda por RUT (HashMap)
    ├── utils/
    │   ├── RutInvalidoException.java # Excepción personalizada para RUT
    │   └── ArchivoUtil.java          # Lectura y validación de archivos .txt
    └── ui/
        └── Main.java                 # Ejecución en consola + interfaz gráfica JOptionPane
