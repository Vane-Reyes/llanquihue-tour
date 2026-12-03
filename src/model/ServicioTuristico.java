package model;

//Clase ServicioTuristico, superclase que representa un servicio turístico genérico
//Se utilizará como base para las subclases RutaGastronomica, PaseoLacustre y ExcursionCultural
public class ServicioTuristico {
    private String nombre;
    private int duracionHoras;

    //Constructor con atributos
    public ServicioTuristico(String nombre, int duracionHoras) {
        setNombre(nombre);
        setDuracionHoras(duracionHoras);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank())
            throw new IllegalArgumentException("El servicio debe tener un nombre");
        this.nombre = nombre.trim();
    }

    public int getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(int duracionHoras) {
        if (duracionHoras < 1){
            throw new IllegalArgumentException("El servicio no puede durar menos de una hora");
        }
        this.duracionHoras = duracionHoras;
    }

    @Override
    public String toString() {
        return "\n::::: " + nombre + " :::::" +
                "\nDuración: " + duracionHoras +  " horas";
    }
}
