package concesionariohilo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Stack;
import java.util.concurrent.Semaphore;

public class Concesionario {

    //Numero de recursos disponibles para los consumidores -> clientes
    private static final int NUM_VEHICULOS = 4;

    //la estructura donde el cliente va a obtener o devolver el recurso
    private final Stack<Vehiculo> vehiculos = new Stack<>();
    private final Semaphore permisos;

    public Concesionario() {

        List<EModeloVehiculo> catalogo = new ArrayList<>(Arrays.asList(EModeloVehiculo.values()));

        Collections.shuffle(catalogo);

        for (int i = 0; i < NUM_VEHICULOS; i++) {

            EModeloVehiculo modelo = catalogo.get(i);
            vehiculos.push(new Vehiculo(i + 1, modelo.getMarca(), modelo.getModelo()));
        }

        permisos = new Semaphore(vehiculos.size(), true);
    }

    public Vehiculo obtenerVehiculo() throws InterruptedException {
        permisos.acquire();
        return vehiculos.pop();
    }

    public void devolverVehiculo(Vehiculo vehiculo) {
        vehiculos.push(vehiculo);
        permisos.release();
    }

}
