package model;

//Clase PaseoLacustre, hereda de ServicioTuristico
//Un servicio turístico realizado en un lago, usando un tipo de embarcación específico
public class PaseoLacustre extends ServicioTuristico{
    private String tipoEmbarcacion;

    //Constructor con atributos
    public PaseoLacustre(String nombre, int duracionHoras, String tipoEmbarcacion) {
        super(nombre, duracionHoras);
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    //Constructor por defecto
    public PaseoLacustre(){

    }

    public String getTipoEmbarcacion() {
        return tipoEmbarcacion;
    }

    public void setTipoEmbarcacion(String tipoEmbarcacion) {
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nTipo de experiencia: Paseo Lacustre." +
                "\nTipo de embarcación: " + tipoEmbarcacion + "\n";
    }
}
