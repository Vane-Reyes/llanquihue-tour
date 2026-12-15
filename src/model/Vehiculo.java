package model;

//Clase Vehiculo, representa un vehículo operativo de la agencia
//No hereda de ninguna clase (no es una Persona), solo implementa Registrable
public class Vehiculo implements Registrable{
    private String tipo;
    private String marca;
    private String patenteOCodigo;

    public Vehiculo(String tipo, String marca, String patenteOCodigo) {
        setTipo(tipo);
        setMarca(marca);
        setPatenteOCodigo(patenteOCodigo);
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        if (tipo == null){
            throw new IllegalArgumentException("El tipo de vehículo no puede ser nulo.");
        }if (tipo.isBlank()) {
            throw new IllegalArgumentException("Debe ingresar el tipo de vehículo para completar el registro.");
        }
        this.tipo = tipo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if (marca == null){
            throw new IllegalArgumentException("La marca del vehículo no puede ser nula.");
        }if (marca.isBlank()) {
            throw new IllegalArgumentException("Debe ingresar la marca del vehículo para completar el registro.");
        }
        this.marca = marca;
    }

    public String getPatenteOCodigo() {
        return patenteOCodigo;
    }

    public void setPatenteOCodigo(String patenteOCodigo) {
        if (patenteOCodigo == null){
            throw new IllegalArgumentException("La patente o código no puede ser nula.");
        }if (patenteOCodigo.isBlank()) {
            throw new IllegalArgumentException("Debe ingresar la patente o código para completar el registro.");
        }
        this.patenteOCodigo = patenteOCodigo;
    }

    @Override
    public String toString() {
        return "Registro de Vehículo" + "\nTipo: " + tipo +
                "\nMarca: " + marca +
                "\nPatente/Código: " + patenteOCodigo;
    }

    @Override
    public void mostrarResumen() {
        System.out.println("Tipo: " + tipo + "\nMarca: " + marca + "\nPatente o código: " + patenteOCodigo);
    }
}
