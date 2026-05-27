package Modelos;
import java.io.Serializable;

public class RefaccionImportada extends Refaccion implements Serializable{
	
	private static final long serialVersionUID = 1L; 
	
	private String paisOrigen;
	private double porcentajeImpuesto;
	
	public RefaccionImportada(String codigo, String nombre, String marca, double precio, int stock, String paisOrigen, double porcentajeImpuesto) {
		super(codigo, nombre, marca, precio, stock);
		
		this.paisOrigen = paisOrigen;
		this.porcentajeImpuesto = porcentajeImpuesto;
	}
	
	public String getPaisOrigen() {
		return paisOrigen;
	}
	
	public double getPorcentajeImpuesto(){
		return porcentajeImpuesto;
	}
	
	// calcular impuesto
	public double getPrecioConImpuesto() {
		return getPrecio() * (1 + porcentajeImpuesto);
	}
	
	@Override
	public String toString() {
		return super.toString() + String.format(" | Importada de: %s | precio con impuesto: $%.2f", paisOrigen, null);
	}
	
}
