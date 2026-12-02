package concesionariohilo;

import java.util.Random;

public class Cliente extends Thread {

    private static final int TIEMPO_MIN = 1000;
    private static final int TIEMPO_MAX = 3000;

    private final int ID;
    private final String NOMBRE_CLIENTE;
    private final Concesionario CONCESIONARIO;
    private final Random random = new Random();

    public Cliente(int ID, String NOMBRE_CLIENTE, Concesionario CONCESIONARIO) {
        this.ID = ID;
        this.NOMBRE_CLIENTE = NOMBRE_CLIENTE;
        this.CONCESIONARIO = CONCESIONARIO;
    }

    @Override
    public void run() {

        Vehiculo vehiculo = null;

        try {
            vehiculo = CONCESIONARIO.obtenerVehiculo();

            System.out.println(NOMBRE_CLIENTE + " ... probando vehiculo ... " + vehiculo.getId() + "  || " + vehiculo.getMarca() + " " + vehiculo.getModelo());
            Thread.sleep(TIEMPO_MIN + random.nextInt(TIEMPO_MAX - TIEMPO_MIN + 1));
            System.out.println(NOMBRE_CLIENTE + " ... termino de probar el vehiculo ... " + vehiculo.getId());

        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            System.out.println("Cliente " + ID + " interrumpido");
        } finally {
            if (vehiculo != null) {
                CONCESIONARIO.devolverVehiculo(vehiculo);
            }
        }

    }
}
