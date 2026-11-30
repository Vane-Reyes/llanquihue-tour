package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;
import model.ServicioTuristico;

//Clase que crea instancias de prueba de los distintos servicios turísticos
//Permite comprobar la jerarquía de herencia sin depender de un archivo externo
public class GestorServicios {
    public ServicioTuristico[] crearServicios() {
        RutaGastronomica servicio1 = new RutaGastronomica("Ruta de los Quesillos de Frutillar", 4, 5);
        RutaGastronomica servicio2 = new RutaGastronomica("Circuito de Sabores del Lago", 3, 4);
        PaseoLacustre servicio3 = new PaseoLacustre("Travesía por el Lago Llanquihue", 2, "Catamarán");
        PaseoLacustre servicio4 = new PaseoLacustre("Paseo al Atardecer en Lancha", 1, "Lancha");
        ExcursionCultural servicio5 = new ExcursionCultural("Visita al Parque Nacional Vicente Pérez Rosales", 5, "Saltos del Petrohué");
        ExcursionCultural servicio6 = new ExcursionCultural("Recorrido Patrimonial de Puerto Varas", 3, "Iglesia del Sagrado Corazón");

        ServicioTuristico[] servicios = {servicio1, servicio2, servicio3, servicio4, servicio5, servicio6};

        return servicios;
    }



}
