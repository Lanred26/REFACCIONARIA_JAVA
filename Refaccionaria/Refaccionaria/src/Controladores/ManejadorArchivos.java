package Controladores;

import Modelos.Refaccion;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ManejadorArchivos {
	private static final String RUTA_TXT = "inventario.txt";
	private static final String RUTA_BIN = "inventario.dat";
	private static final String RUTA_VENTAS = "ventas.txt";
	
	
	public static void guardarInventarioTXT(List<Refaccion>lista) {
		try(BufferedWriter bw = new BufferedWriter(new FileWriter(RUTA_TXT))){
			bw.write("INVENTARIO");
			bw.newLine();
			bw.write("Generado: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
			bw.newLine();
			bw.write("-------------------------------------");
			bw.newLine();
			for (Refaccion r : lista) {
				bw.write(r.toString());
				bw.newLine();
			}
			System.out.println("Ok inventario guardado");
		} catch (IOException e) {
			System.err.println("Error no se pudo guardar" + e.getMessage());
		}
	}
	
	
	
	// leer el inventario desde .txt e imprimirlo
	public static void leerInventarioTXT() {
		
		try (BufferedReader br = new BufferedReader(new FileReader(RUTA_TXT))){
			String linea;
			while ((linea = br.readLine()) != null) {
				System.out.println(linea);
			}
		}catch (FileNotFoundException e) {
			System.err.println("Error archivo no encontrado: " + RUTA_TXT);
		}catch (IOException e) {
			System.err.println("Error de lectura de archivo: " + e.getMessage());
		}
	}
	
	
	
	// Serializacion de la lista en un archivo binario
	public static void guardarInventarioBinario(List<Refaccion> lista) {
		try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(RUTA_BIN))){
			oos.writeObject(lista);
			System.out.println("Ok inventario guardado en binario");
		}catch (IOException e) {
			System.err.println("Error no se pudo guardar en binario" + e.getMessage());
		}
	}
	
	
	
	// Desearializa la lista desde el archivo binario
	@SuppressWarnings("unchecked") public static List<Refaccion> cargarInventarioBinario(){
		try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(RUTA_BIN))){
			List<Refaccion> lista = (List<Refaccion>) ois.readObject();
			System.out.println("Ok inventario cargado desde el binario");
			return lista;
		}catch (FileNotFoundException e) {
			System.out.println("Informacion no existente en el archivo binario previo. iniciando vacio");
			return new ArrayList<>();
		}catch (IOException | ClassNotFoundException e) {
			System.err.println("Error al cargar binario " + e.getMessage());
			return new ArrayList<>();
		}
	}
	
	
	// Agregar registro de ventas en el archivo de texto de las ventas
	public static void registrarVentaTXT(String codigoProducto, String nombreProducto, int cantidad, double total) {
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(RUTA_VENTAS, true))) {
			String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
			bw.write(String.format("[%s] Venta: %s (%s) | Cant: %d | total: $%.2f", fecha, nombreProducto, codigoProducto, cantidad, total));
			bw.newLine();
		}catch (IOException e) {
			System.err.println("Error no se pudo registrat la venta: " + e.getMessage());
		}
	}
	
}
