# 🏞️ LlanquihueTourApp

## 👩‍💻 Autor
- Vanessa Catalina Reyes González
- Sección 004A — Carrera Analista Programador Computacional
- Sede Virtual

## 📋 Descripción general
Sistema para cargar, buscar por nombre y filtrar tours de Llanquihue Tour desde un archivo de texto.

## 🧬 Objetivo Semana 6
Esta semana se incorporó un sistema independiente de servicios turísticos para practicar herencia simple: una superclase `ServicioTuristico` con los datos comunes (nombre, duración), y tres subclases (`RutaGastronomica`, `PaseoLacustre`, `ExcursionCultural`) que heredan de ella y agregan su propio atributo específico, usando `super()` en sus constructores y sobrescribiendo `toString()`. Esta parte no se relaciona con los tours; es un ejercicio aparte dentro del mismo proyecto.

## 🔁 Objetivo Semana 7
Esta semana se amplió el sistema de servicios turísticos para aplicar polimorfismo con colecciones genéricas. Se agregó el método `mostrarInformacion()` en `ServicioTuristico`, sobrescrito (`@Override`) en `RutaGastronomica`, `PaseoLacustre` y `ExcursionCultural`, cada una reutilizando `super.mostrarInformacion()` y agregando su propia información. `GestorServicios` ahora devuelve una `List<ServicioTuristico>` (antes era un arreglo) con al menos cinco objetos combinando las distintas subclases, y `Main` recorre esa lista con un `for-each`, invocando `mostrarInformacion()` de forma polimórfica desde la referencia de tipo `ServicioTuristico`.

## 🗂️ Estructura del proyecto
- `src/model`: clase Tour (datos de cada tour, compuesto por Lugar y Guia como atributos), clase Lugar (datos del lugar donde ocurre el Tour), clase Persona (entrega información personal), clase Guia (datos profesionales del guía, hereda de Persona), clase ServicioTuristico (superclase de servicios turísticos, con `mostrarInformacion()`), clase RutaGastronomica (hereda de ServicioTuristico, agrega número de paradas y sobrescribe `mostrarInformacion()`), clase PaseoLacustre (hereda de ServicioTuristico, agrega tipo de embarcación y sobrescribe `mostrarInformacion()`), clase ExcursionCultural (hereda de ServicioTuristico, agrega lugar histórico y sobrescribe `mostrarInformacion()`).
- `src/data`: clase GestorDatos (lee el archivo, valida los datos y crea los objetos), clase GestorServicios (crea y devuelve una `List<ServicioTuristico>` con instancias de prueba de los servicios turísticos, combinando las distintas subclases).
- `src/service`: clase `TourService`, que centraliza las operaciones sobre la lista de tours: `agregarTodos` (carga los tours en el servicio), `listar` (devuelve todos los tours), `buscar` (busca un tour por su nombre) y `filtrarPorPrecio` (devuelve los tours con precio mayor a un valor dado).
- `src/ui`: clase Main (ejecuta el programa).
- `resources/tours.txt`: datos de origen.

## ⚙️ Instrucciones para clonar y ejecutar
1. Clonar el repositorio: `git clone https://github.com/Vane-Reyes/llanquihue-tour.git`
2. Abrir el proyecto en IntelliJ IDEA.
3. Ejecutar la clase `Main` ubicada en `src/ui`.

## 🔗 Repositorio GitHub
https://github.com/Vane-Reyes/llanquihue-tour

## 📅 Fecha de entrega
- `Versión 1: 16/11/2026` — Carga de tours desde archivo de texto (estructura inicial: Tour, GestorDatos, Main).
- `Versión 2: 23/11/2026` — Composición con Lugar, validación con try-catch, búsqueda simple y capa de servicio (TourService).
- `Versión 3: 30/11/2026` — Clases Persona y Guia (herencia y composición), en respuesta al feedback de la Sumativa 2.
- `Versión 4: 30/11/2026` — Jerarquía de herencia con ServicioTuristico, RutaGastronomica, PaseoLacustre y ExcursionCultural.
- `Versión 5: 07/12/2026` — Método mostrarInformacion() sobrescrito en la jerarquía de ServicioTuristico, colección polimórfica (List<ServicioTuristico>) en GestorServicios, recorrido con for-each en Main.
- `Versión 6: 12/12/2026` — Simplifica el recorrido de servicios en Main, aplicando polimorfismo puro (sin instanceof), según feedback de la Actividad Formativa 5.
