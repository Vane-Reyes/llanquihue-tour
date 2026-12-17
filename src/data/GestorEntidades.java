package data;

import model.Equipamiento;
import model.Guia;
import model.Registrable;
import model.Vehiculo;

import java.util.ArrayList;

//Clase que administra una colección polimórfica de entidades Registrable (Guia, Vehiculo, Equipamiento)
public class GestorEntidades {
    private final ArrayList<Registrable> registros = new ArrayList<>();

    public void agregar(Registrable entidad) {
        registros.add(entidad);
    }

    public void mostrarRegistro() {
        System.out.println("\n===== RESUMEN DE ENTIDADES REGISTRADAS =====\n");
        //Recorrer Lista y registrar todo
        for (Registrable r : registros) {
            if (r instanceof Guia) {
                System.out.println(" -> Este es un Guía Turístico");
            } else if (r instanceof Vehiculo) {
                System.out.println(" -> Este es un vehículo");
            } else if (r instanceof Equipamiento equipo) {
                System.out.println(" -> Este es un equipamiento");
                if (equipo.getCantidadDisponible() == 0) {
                    System.out.println(" SIN STOCK, POR FAVOR REPONER");
                }
            }
            System.out.println(r.mostrarResumen());
            System.out.println("-----------------------------");
        }
        System.out.println();
    }

    public ArrayList<Registrable> getRegistros() {
        return registros;
    }
}
