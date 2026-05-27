package Controladores;

import Excepciones.ValidacionException;
import Modelos.Refaccion;
import Modelos.RefaccionNacional;
import Modelos.RefaccionImportada;

public class Main {
    public static void main(String[] args) {
    	//cargar desde binario
        InventarioRefaccionaria refaccionaria = new InventarioRefaccionaria();
        refaccionaria.cargarDesdeArchivo();
        
        //incio hilo autosave
        HiloAutosave autosave = new HiloAutosave(refaccionaria);
        autosave.start();
        
        System.out.println("--- PRUEBAS CORRECTAS ---");
        try {
            refaccionaria.registrarRefaccion(new RefaccionNacional("FIL-1234", "Filtro de aceite", "Gonher", 189.55, 20, "Autopartes MX"));
            refaccionaria.registrarRefaccion(new RefaccionImportada("BOM-4411", "Bomba de agua", "Interfil", 1300.00, 5, "Alemania", 0.16));
            // Prueba con nomenclatura correcta para Vazlo (familia 10)
            refaccionaria.registrarRefaccion("10-8954", "Tornillo estabilizador", "Vazlo", 250.00, 15);
            System.out.println("Productos agregados con éxito.");
        } catch(ValidacionException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        System.out.println("\n--- PRUEBAS ERRÓNEAS ---");
        try {
            refaccionaria.registrarRefaccion(new RefaccionNacional("pandeajo", "Filtro de aceite", "Frili", 189.55, 20, "X"));
        } catch(ValidacionException e) {
            System.out.println("Capturando (código erróneo): " + e.getMessage());
        }
        
        try {
            refaccionaria.registrarRefaccion(new RefaccionNacional("BIA-4567", "Bujía", "NGK", -69.55, 20, "Y"));
        } catch(ValidacionException e) {
            System.out.println("Capturando (precio erróneo): " + e.getMessage());
        }
        
        try {
            System.out.println("\nVendemos más de lo que hay en stock:");
            refaccionaria.realizarVenta("FIL-1234", 21);
        } catch (ValidacionException e) {
            System.out.println("Capturando (venta sin stock): " + e.getMessage());
        }
        
        System.out.println("\n --- Venta Valida ---");
        try {
        	double total = refaccionaria.realizarVenta("FIL-1234", 3);
        	System.out.printf("Venta exitosa, total: $%.2f%n", total);
        	//registrar venta de archivo
        	Refaccion r = refaccionaria.buscarPorCodigo("FIL-1234");
        	ManejadorArchivos.registrarVentaTXT("FIL-1234", r.getNombre(), 3, total);
        }catch (ValidacionException e) {
        	System.out.println("Error venta: " + e.getMessage());
        }
        
        System.out.println("\n--- Estado Final del Inventario ---");
        for(Refaccion r : refaccionaria.getListaRefacciones()) {
            System.out.println(r);
        }
        
        // guardar inventario
        ManejadorArchivos.guardarInventarioTXT(refaccionaria.getListaRefacciones());
        ManejadorArchivos.guardarInventarioBinario(refaccionaria.getListaRefacciones());
    }
}