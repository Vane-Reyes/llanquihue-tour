package model;

//Clase Guía, que tiene atributos para entregar información profesional
//Hereda la clase persona / un guía ES una persona, por lo que se utiliza extends
public class Guia extends Persona implements Registrable{
    private int anosExperiencia;
    private boolean tieneRegistroOficial;
    private String idiomas;
    private String especialidad;

    //Constructor con atributos
    public Guia(String nombre, int edad, String correo, int anosExperiencia, boolean tieneRegistroOficial, String idiomas, String especialidad) {
        super(nombre, edad, correo);
        setAnosExperiencia(anosExperiencia);
        setTieneRegistroOficial(tieneRegistroOficial);
        this.idiomas = idiomas;
        this.especialidad = especialidad;
    }

    public int getAnosExperiencia() {
        return anosExperiencia;
    }

    public void setAnosExperiencia(int anosExperiencia) {
        if (anosExperiencia < 1) {
            throw new IllegalArgumentException("No puede tener menos de 1 año de experiencia");
        }
        this.anosExperiencia = anosExperiencia;
    }

    public boolean isTieneRegistroOficial() {
        return tieneRegistroOficial;
    }

    public void setTieneRegistroOficial(boolean tieneRegistroOficial) {
        this.tieneRegistroOficial = tieneRegistroOficial;
    }

    public String getIdiomas() {
        return idiomas;
    }

    public void setIdiomas(String idiomas) {
        this.idiomas = idiomas;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public String toString() {
        //se crea el atributo estadoRegistro, para dar formato a la condición booleana
        String estadoRegistro;
        if (tieneRegistroOficial){
            estadoRegistro = "Registro al día";
        }else{
            estadoRegistro = "Pendiente";
        }
        return "\n-----Guía Turístico-----"
                + super.toString() +
                "\nAños de Experiencia: " + anosExperiencia +
                "\nRegistro Oficial: " + estadoRegistro +
                "\nIdiomas: " + idiomas +
                "\nEspecialidad: " + especialidad;
    }

    @Override
    public void mostrarResumen() {
        System.out.println("Datos de Registro" + "\nTipo: Guía Turístico" + "\nNombre: " + getNombre() + "\nAños de experiencia:  " + anosExperiencia + "\nEspecialidad: " + especialidad);

        System.out.println();
    }
}
