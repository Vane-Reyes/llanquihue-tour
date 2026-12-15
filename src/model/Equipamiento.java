package model;

//Clase Equipamiento, representa un implemento turístico (ej. bastones, carpas)
//No hereda de ninguna clase, solo implementa Registrable
public class Equipamiento implements Registrable{
    private String nombreEquipamiento;
    private int cantidadDisponible;
    private String estado;

    public Equipamiento(String nombreEquipamiento, int cantidadDisponible, String estado) {
       setNombreEquipamiento(nombreEquipamiento);
        setCantidadDisponible(cantidadDisponible);
        setEstado(estado);
    }

    public String getNombreEquipamiento() {
        return nombreEquipamiento;
    }

    public void setNombreEquipamiento(String nombreEquipamiento) {
        if (nombreEquipamiento == null){
            throw new IllegalArgumentException("El nombre no puede ser nulo.");
        }if (nombreEquipamiento.isBlank()) {
            throw new IllegalArgumentException("Debe ingresar el nombre del equipamiento para completar el registro.");
        }
        this.nombreEquipamiento = nombreEquipamiento;
    }

    public int getCantidadDisponible() {
        return cantidadDisponible;
    }

    public void setCantidadDisponible(int cantidadDisponible) {
        if (cantidadDisponible < 0){
            throw new IllegalArgumentException("La cantidad no puede ser menor a 0");
        }if (cantidadDisponible == 0) {
            System.out.println("NO HAY STOCK, POR FAVOR COMPRAR");
        }
        this.cantidadDisponible = cantidadDisponible;
    }

    public void setCantidadTexto(String cantidadTexto) {
        try {
            int cant = Integer.parseInt(cantidadTexto);
            setCantidadDisponible(cant);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("La cantidad debe ser un valor numérico, no una palabra.");
        }
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (estado == null){
            throw new IllegalArgumentException("El estado no puede ser nulo.");
        }if (estado.isBlank()) {
            throw new IllegalArgumentException("Debe ingresar el estado del equipamiento para completar el registro.");
        }
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Registro de Equipamiento" + "\nNombre: " + nombreEquipamiento +
                "\nCantidad disponible: " + cantidadDisponible +
                "\nEstado: " + estado;
    }

    @Override
    public void mostrarResumen() {
        System.out.println("Nombre: " + nombreEquipamiento +
                "\nCantidad disponible: " + cantidadDisponible +
                "\nEstado: " + estado);
    }
}
