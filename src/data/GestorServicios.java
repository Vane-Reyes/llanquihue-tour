package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;
import model.ServicioTuristico;
import java.util.List;
import java.util.ArrayList;

//Clase que crea instancias de prueba de los distintos servicios turísticos
//Permite comprobar la jerarquía de herencia sin depender de un archivo externo
public class GestorServicios {
    public List<ServicioTuristico> crearServicios() {
        //Colección polimórfica de tipo List
        List<ServicioTuristico> listaServicios = new ArrayList<>();

        //Agregar servicios turísticos
        listaServicios.add(new RutaGastronomica("Sabores de Puerto Varas", 3, 4));
        listaServicios.add(new PaseoLacustre("Navegación por el Lago Todos los Santos", 4, "Catamarán"));
        listaServicios.add(new ExcursionCultural("Recorrido por el Museo Colonial Alemán", 2, "Museo Colonial Alemán de Frutillar"));
        listaServicios.add(new RutaGastronomica("Ruta de la Cerveza Artesanal", 3, 3));
        listaServicios.add(new PaseoLacustre("Atardecer en Kayak por el Lago Llanquihue", 2, "Kayak"));

        return listaServicios;
    }
}