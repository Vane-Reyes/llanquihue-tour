package model;

//Clase Persona, que tiene atributos para entregar información personal
//Se utilizará como atributo en la clase Guia
public class Persona {
    private String nombre;
    private int edad;
    private String correo;

    //Constructor con atributos
    public Persona(String nombre, int edad, String correo) {
        this.nombre = nombre;
        setEdad(edad);
        this.correo = correo;
    }

    //Constructor por defecto
    public Persona(){
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if (edad < 18) {
            throw new IllegalArgumentException("La edad no puede ser menor a 18");
        }
        this.edad = edad;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    @Override
    public String toString() {
        return "\nNombre: " + nombre +
                "\nEdad: " + edad +
                "\nCorreo: " + correo;
    }
}
