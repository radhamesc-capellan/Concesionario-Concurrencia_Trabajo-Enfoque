package concesionariohilo;

public class Main {

    private static final int NUM_CLIENTES = 9;

    public static void main(String[] args) {

        Concesionario concesionario = new Concesionario();
        Cliente[] clientes = new Cliente[NUM_CLIENTES];

        //Se instancia los 9 clientes
        for (int i = 0; i < NUM_CLIENTES; i++) {
            clientes[i] = new Cliente(i + 1, "Cliente " + (i + 1), concesionario);
        }

        //inicio todos los hilos al mismo tiempo, osea los 9 clientes
        for (int i = 0; i < NUM_CLIENTES; i++) {
            clientes[i].start();
        }
    }

}
