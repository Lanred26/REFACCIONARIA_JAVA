package Controladores;

import Excepciones.ValidacionException;
import Modelos.Validador;
import Modelos.Refaccion;
import java.util.ArrayList;
import java.util.List;

public class InventarioRefaccionaria {
	private List<Refaccion> listaRefacciones;
	public InventarioRefaccionaria() {
		this.listaRefacciones = new ArrayList<>();
	}
	
	public void registrarRefaccion(String codigo, String nombre, String marca, double precio, int stock) throws ValidacionException{
		Validador.validarCodigo(codigo);
		Validador.validarTexto(nombre, "Nombre de la Refaccion");
		Validador.validarTexto(marca, "Marca");
		Validador.validarPrecio(precio);
		Validador.validarStock(stock);
		
		if (buscarPorCodigo(codigo) != null) {
			throw new ValidacionException("Ya existe una refaccion registrada al codigo: " + codigo);
		}
		Refaccion nueva = new Refaccion(codigo, nombre, marca, precio, stock);
		listaRefacciones.add(nueva);
	}
	
	public Refaccion buscarPorCodigo(String codigo) {
		for(Refaccion r: listaRefacciones) {
			if(r.getCodigo().equalsIgnoreCase(codigo)) {
				return r;
			}
		}
		return null;
	}
	
	public double realizarVenta(String codigo, int cantidad) throws ValidacionException {
		Refaccion r = buscarPorCodigo(codigo);
		if (r == null) {
			throw new ValidacionException("La refaccion con codigo " + codigo + " no existe en el catalogo. ");
		}
		if (cantidad <= 0) {
			throw new ValidacionException("La cantidad a vender debe ser mayor a 0");
		}
		if (r.getStock() < cantidad) {
			throw new ValidacionException("Stock insuficiente. Unidades disponibles: " + r.getStock());
		}
		r.setStock(r.getStock() - cantidad);
		return r.getPrecio() * cantidad;
	}
	
	public List<Refaccion> getListaRefacciones(){
	    return new ArrayList<>(listaRefacciones);
	}
	
	public void cargarDesdeArchivo() {
	    List<Refaccion> cargadas = ManejadorArchivos.cargarInventarioBinario();
	    listaRefacciones.addAll(cargadas);
	}
	
	public void registrarRefaccion(Refaccion refaccion) throws ValidacionException {
	    Validador.validarCodigo(refaccion.getCodigo());
	    Validador.validarTexto(refaccion.getNombre(), "Nombre");
	    Validador.validarTexto(refaccion.getMarca(), "Marca");
	    Validador.validarPrecio(refaccion.getPrecio());
	    Validador.validarStock(refaccion.getStock());
	    if (buscarPorCodigo(refaccion.getCodigo()) != null) {
	        throw new ValidacionException("Ya existe una refaccion con codigo: " + refaccion.getCodigo());
	    }
	    listaRefacciones.add(refaccion);
	}
}
