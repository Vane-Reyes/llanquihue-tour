package model;

//Clase ExcursionCultural, hereda de ServicioTuristico
//Un recorrido enfocado en patrimonio o historia, asociado a un lugar histórico específico
public class ExcursionCultural extends ServicioTuristico{
    private String lugarHistorico;

    //Constructor con atributos
    public ExcursionCultural(String nombre, int duracionHoras, String lugarHistorico) {
        super(nombre, duracionHoras);
        this.lugarHistorico = lugarHistorico;
    }

    //Constructor por defecto
    public ExcursionCultural() {
    }

    public String getLugarHistorico() {
        return lugarHistorico;
    }

    public void setLugarHistorico(String lugarHistorico) {
        this.lugarHistorico = lugarHistorico;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nTipo de experiencia: Excursión Cultural" +
                "\nLugar Historico: " + lugarHistorico + "\n";
    }
}
