package Modelos;
import java.io.Serializable;

public class RefaccionNacional extends Refaccion implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private String proveedorNacional;
	
	public RefaccionNacional(String codigo, String nombre, String marca, double precio, int stock, String proveedorNacional) {
		super(codigo, nombre, marca, precio, stock); // llama al constructor padre
		this.proveedorNacional = proveedorNacional;
	}
	
	public String getProveedorNacional() {
		return proveedorNacional;
	}
	
	public void setProveedorNacional(String p) {
		this.proveedorNacional = p;
	}
	
	@Override
	public String toString() {
		return super.toString() + " | Nacional - Proveedor: " + proveedorNacional;
	}
}
