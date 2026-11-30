# 🏞️ LlanquihueTourApp

## 👩‍💻 Autor
- Vanessa Catalina Reyes González
- Sección 004A — Carrera Analista Programador Computacional
- Sede Virtual

## 📋 Descripción general
Sistema para cargar, buscar por nombre y filtrar tours de Llanquihue Tour desde un archivo de texto.

## 🧬 Objetivo Semana 6
Esta semana se incorporó un sistema independiente de servicios turísticos para practicar herencia simple: una superclase `ServicioTuristico` con los datos comunes (nombre, duración), y tres subclases (`RutaGastronomica`, `PaseoLacustre`, `ExcursionCultural`) que heredan de ella y agregan su propio atributo específico, usando `super()` en sus constructores y sobrescribiendo `toString()`. Esta parte no se relaciona con los tours; es un ejercicio aparte dentro del mismo proyecto.

## 🗂️ Estructura del proyecto
- `src/model`: clase Tour (datos de cada tour, compuesto por Lugar y Guia como atributos), clase Lugar (datos del lugar donde ocurre el Tour), clase Persona (entrega información personal), clase Guia (datos profesionales del guía, hereda de Persona), clase ServicioTuristico (superclase de servicios turísticos), clase RutaGastronomica (hereda de ServicioTuristico, agrega número de paradas), clase PaseoLacustre (hereda de ServicioTuristico, agrega tipo de embarcación), clase ExcursionCultural (hereda de ServicioTuristico, agrega lugar histórico).
- `src/data`: clase GestorDatos (lee el archivo, valida los datos y crea los objetos), clase GestorServicios (crea instancias de prueba de los servicios turísticos).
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
