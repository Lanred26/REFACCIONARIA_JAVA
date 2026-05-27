package Controladores;

import Modelos.Refaccion;
import java.util.List;

/**
 * Hilo de autosave: guarda el inventario automaticamente cada 30 segundos.
 * Demuestra manejo de hilos y concurrencia.
 */
public class HiloAutosave extends Thread {

    private final InventarioRefaccionaria inventario;
    private volatile boolean activo = true; // volatile para visibilidad entre hilos

    public HiloAutosave(InventarioRefaccionaria inventario) {
        this.inventario = inventario;
        setDaemon(true); // muere cuando cierra la app
        setName("Hilo-Autosave");
    }

    public void detener() {
        activo = false;
    }

    @Override
    public void run() {
        System.out.println("[Autosave] Hilo iniciado.");
        while (activo) {
            try {
                Thread.sleep(30_000); // espera 30 segundos
                List<Refaccion> lista = inventario.getListaRefacciones();
                ManejadorArchivos.guardarInventarioBinario(lista);
                ManejadorArchivos.guardarInventarioTXT(lista);
                System.out.println("[Autosave] Guardado automatico completado.");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        System.out.println("[Autosave] Hilo detenido.");
    }
}