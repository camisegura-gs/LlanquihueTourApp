# LlanquihueTourApp

Sistema de gestión de servicios turísticos desarrollado en Java para la agencia **Llanquihue Tour**, como parte de la asignatura **Desarrollo Orientado a Objetos I** (Duoc UC Online).

## Avances Semana 7: Polimorfismo y Colecciones Genéricas

En esta etapa se evolucionó la jerarquía de clases existente para aplicar **polimorfismo** y gestión dinámica mediante **colecciones genéricas**:

* **Sobrescritura de métodos (`@Override`):** Se incorporó el método `mostrarInformacion()` en la superclase `ServicioTuristico` y se sobrescribió en cada una de las subclases (`RutaGastronomica`, `PaseoLacustre` y `ExcursionCultural`) para desplegar sus atributos específicos.
* **Colección polimórfica:** En `GestorServicios` se declaró una lista genérica `List<ServicioTuristico>` donde se almacenan instancias combinadas de las distintas subclases (6 servicios turísticos en total).
* **Recorrido polimórfico:** Mediante un bucle `for-each` sobre referencias de tipo `ServicioTuristico`, el sistema invoca `mostrarInformacion()` delegando en tiempo de ejecución el comportamiento correspondiente a cada subclase sin necesidad de utilizar `instanceof`.

## Estructura del Proyecto

El código fuente se encuentra organizado en paquetes según responsabilidades:

```text
LlanquihueTourApp/
├── resources/
│   └── tours.txt                 # Archivo de datos para carga de catálogo base
└── src/
    ├── model/                    # Clases del dominio y jerarquía de servicios
    │   ├── Tour.java
    │   ├── ServicioTuristico.java
    │   ├── RutaGastronomica.java
    │   ├── PaseoLacustre.java
    │   └── ExcursionCultural.java
    ├── data/                     # Gestión de datos y colecciones polimórficas
    │   ├── GestorDatos.java
    │   └── GestorServicios.java
    └── ui/                       # Punto de entrada y salida por consola
        └── Main.java
