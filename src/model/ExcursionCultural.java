package model;

//Clase ExcursionCultural, hereda de ServicioTuristico
//Un recorrido enfocado en patrimonio o historia, asociado a un lugar histórico específico
public class ExcursionCultural extends ServicioTuristico{
    private String lugarHistorico;

    //Constructor con atributos
    public ExcursionCultural(String nombre, int duracionHoras, String lugarHistorico) {
        super(nombre, duracionHoras);
        setLugarHistorico(lugarHistorico);
    }

    public String getLugarHistorico() {
        return lugarHistorico;
    }

    public void setLugarHistorico(String lugarHistorico) {
        if (lugarHistorico == null || lugarHistorico.isBlank())
            throw new IllegalArgumentException("Se debe ingresar el nombre de un lugar histórico");
        this.lugarHistorico = lugarHistorico.trim();
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nTipo de experiencia: Excursión Cultural" +
                "\nLugar Historico: " + lugarHistorico + "\n";
    }

    //Sobreescritura
    @Override
    public void mostrarInformacion(){
        System.out.println("::: Excursión Cultural :::");
        super.mostrarInformacion();
        System.out.println("Lugar Historico: " + lugarHistorico + "\n");
    }
}
