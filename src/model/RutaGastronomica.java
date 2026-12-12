package model;

//Clase RutaGastronomica, hereda de ServicioTuristico
//Un recorrido centrado en gastronomía local, con un número definido de paradas
public class RutaGastronomica extends ServicioTuristico{
    private int numeroDeParadas;

    //Constructor con atributos
    public RutaGastronomica(String nombre, int duracionHoras, int numeroDeParadas) {
        super(nombre, duracionHoras);
        setNumeroDeParadas(numeroDeParadas);
    }

    public int getNumeroDeParadas() {
        return numeroDeParadas;
    }

    public void setNumeroDeParadas(int numeroDeParadas) {
        if (numeroDeParadas < 1){
            throw new IllegalArgumentException("Debe existir mínimo una parada en la ruta");
        }
        this.numeroDeParadas = numeroDeParadas;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nTipo de experiencia: Ruta Gastronómica." +
                "\nNúmero de paradas: " + numeroDeParadas + "\n";
    }

    //Sobreescritura
    @Override
    public void mostrarInformacion(){
        System.out.println("::: Ruta Gastronómica :::");
        super.mostrarInformacion();
        System.out.println("Número de paradas: " + numeroDeParadas + "\n");
    }
}
