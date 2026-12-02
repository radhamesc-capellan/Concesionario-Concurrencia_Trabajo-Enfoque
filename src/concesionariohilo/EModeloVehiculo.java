package concesionariohilo;

public enum EModeloVehiculo {
    SEAT_IBIZA("SEAT", "Ibiza"),
    SEAT_LEON("SEAT", "Leon"),
    TOYOTA_COROLLA("Toyota", "Corolla"),
    TOYOTA_YARIS("Toyota", "Yaris"),
    FORD_FOCUS("Ford", "Focus"),
    FORD_FIESTA("Ford", "Fiesta"),
    VOLKSWAGEN_GOLF("Volkswagen", "Golf"),
    VOLKSWAGEN_POLO("Volkswagen", "Polo"),
    RENAULT_CLIO("Renault", "Clio"),
    PEUGEOT_208("Peugeot", "208"),
    OPEL_CORSA("Opel", "Corsa"),
    HYUNDAI_TUCSON("Hyundai", "Tucson");

    private final String marca;
    private final String modelo;

    private EModeloVehiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

}
