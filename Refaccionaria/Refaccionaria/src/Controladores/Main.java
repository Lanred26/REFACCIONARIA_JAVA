package Controladores;

import Excepciones.ValidacionException;
import  Modelos.Refaccion;

public class Main {
	public static void main(String[] args) {
		InventarioRefaccionaria refaccionaria = new InventarioRefaccionaria();
		System.out.println("--- PRUEBAS CORRECTAS ---");
		try {
			refaccionaria.registrarRefaccion("FIL-1234", "Filtro de aceite", "Frili", 189.55, 20);
			refaccionaria.registrarRefaccion("BOM-4411", "Bomba de agua", "Bomb", 1300.00, 5);
			System.out.println("Productos agregados con exito.");
		} catch(ValidacionException e) {
			System.out.println("Error: " + e.getMessage());
		}
		System.out.println("\n--- PRUEBAS ERRONEAS---");
		try {
			refaccionaria.registrarRefaccion("pandeajo", "Filtro de aceite", "Frili", 189.55, 20);
		} catch(ValidacionException e) {
			System.out.println("Capturando (codigo erroneo): " +e.getMessage());
		}
		try {
			refaccionaria.registrarRefaccion("BIA-4567", "Bujia", "Frili", -69.55, 20);
		} catch(ValidacionException e) {
			System.out.println("Capturando (precio erroneo): " +e.getMessage());
		}
		try {
			System.out.println("\n Vendemos mas de lo que hay en stock");
			refaccionaria.realizarVenta("FIL-1234", 21);
		} catch (ValidacionException e) {
			System.out.println("Capturando (venta sin stock): " +e.getMessage());
		}
		System.out.println("\n ---Estado Final del Inventario---");
		for(Refaccion r : refaccionaria.getListaRefacciones()) {
			System.out.println(r);
		}
	}
}
