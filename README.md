# LlanquihueTourApp - Semana 6

Sistema de gestión desarrollado en Java para digitalizar la operación de la agencia de turismo **Llanquihue Tour**.

## Objetivo de la Semana 6
Implementar una jerarquía de clases utilizando **herencia simple** en Java para modelar de manera flexible y extensible los distintos servicios turísticos ofrecidos por la agencia. Se aplican conceptos de reutilización de atributos comunes, uso de `super(...)` en constructores y sobrescritura del método `toString()`.

## Estructura del Proyecto y Clases Creadas

El proyecto está organizado por responsabilidad en los siguientes paquetes:

* **`model/`**: Contiene la jerarquía de clases de los servicios turísticos:
  * `ServicioTuristico`: Superclase base con los atributos comunes `nombre` y `duracionHoras`.
  * `RutaGastronomica`: Subclase que hereda de `ServicioTuristico` e incorpora el atributo `numeroDeParadas`.
  * `PaseoLacustre`: Subclase que hereda de `ServicioTuristico` e incorpora el atributo `tipoEmbarcacion`.
  * `ExcursionCultural`: Subclase que hereda de `ServicioTuristico` e incorpora el atributo `lugarHistorico`.
* **`data/`**:
  * `GestorServicios`: Clase encargada de instanciar objetos de prueba de cada subclase (`RutaGastronomica`, `PaseoLacustre` y `ExcursionCultural`) y desplegar su información.
* **`ui/`**:
  * `Main`: Clase principal que ejecuta la aplicación por consola e invoca a `GestorServicios` para visualizar los resultados.

## Instrucciones para Ejecutar `Main`

1. Clonar o descargar este repositorio en tu equipo local.
2. Abrir el proyecto en un IDE compatible con Java (como IntelliJ IDEA o Apache NetBeans) con JDK configurado.
3. Navegar hasta el paquete `ui` y abrir el archivo `Main.java`.
4. Ejecutar el método `main` (clic derecho sobre `Main.java` -> **Run 'Main.main()'**) para visualizar en consola el listado de servicios turísticos creados.