package concesionariohilo;

//la clase Vehiculo es el Recurso
public class Vehiculo {

    private final int ID;
    private final String MARCA;
    private final String MODELO;

    public Vehiculo(int id, String marca, String modelo) {
        this.ID = id;
        this.MARCA = marca;
        this.MODELO = modelo;
    }

    public int getId() {
        return ID;
    }

    public String getMarca() {
        return MARCA;
    }

    public String getModelo() {
        return MODELO;
    }
}
