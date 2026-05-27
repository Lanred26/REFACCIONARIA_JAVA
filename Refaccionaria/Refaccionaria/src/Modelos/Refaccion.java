package Modelos;
import java.io.Serializable;

public class Refaccion implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private String codigo;
	private String nombre;
	private String marca;
	private double precio;
	private int stock;
	
	public Refaccion(String codigo, String nombre, String marca, double precio, int stock) {
	this.codigo = codigo;
	this.nombre = nombre;
	this.marca = marca;
	this.precio = precio;
	this.stock = stock;
	}
	
	public String getCodigo() { return codigo;}
	public String getNombre() { return nombre;}
	public void setNombre(String nombre) {this.nombre = nombre;}
	public String getMarca() { return marca;}
	public void setMarca(String marca) {this.marca = marca;}
	public double getPrecio() { return precio;}
	public void setPrecio(double precio) { this.precio = precio;}
	public int getStock() {return stock;}
	public void setStock( int stock) { this.stock = stock;}
	
	@Override 
	public String toString() {
		return String.format("[%s] %s - %s | Precio: $%.2f | Stock: %d pzas ", codigo, nombre, marca, precio, stock);
	}
}
