package model;

//Clase PaseoLacustre, hereda de ServicioTuristico
//Un servicio turístico realizado en un lago, usando un tipo de embarcación específico
public class PaseoLacustre extends ServicioTuristico{
    private String tipoEmbarcacion;

    //Constructor con atributos
    public PaseoLacustre(String nombre, int duracionHoras, String tipoEmbarcacion) {
        super(nombre, duracionHoras);
        setTipoEmbarcacion(tipoEmbarcacion);
    }

    public String getTipoEmbarcacion() {
        return tipoEmbarcacion;
    }

    public void setTipoEmbarcacion(String tipoEmbarcacion) {
        if (tipoEmbarcacion == null || tipoEmbarcacion.isBlank())
            throw new IllegalArgumentException("Se debe ingresar el tipo de embarcación");
        this.tipoEmbarcacion = tipoEmbarcacion.trim();
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nTipo de experiencia: Paseo Lacustre." +
                "\nTipo de embarcación: " + tipoEmbarcacion + "\n";
    }

    //Sobreescritura
    @Override
    public void mostrarInformacion(){
        System.out.println("::: Paseo Lacustre :::");
        super.mostrarInformacion();
        System.out.println("Tipo de embarcación: " + tipoEmbarcacion + "\n");
    }
}
