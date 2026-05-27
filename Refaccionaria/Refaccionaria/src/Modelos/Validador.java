package Modelos;

import Excepciones.ValidacionException;
import java.util.regex.Pattern;

public class Validador{
	private static final String REGEX_CODIGO = "^[A-Z]{3}-\\d{4}";
	public static void validarCodigo(String codigo) throws ValidacionException{
		if (codigo == null || !Pattern.matches(REGEX_CODIGO, codigo)) {
			throw new ValidacionException("El codigo debe de tener 3 letras MAYUSCULAS, un guion y 4 numeros (EJ codigo: ABC-1234). ");
		}
	}
	public static void validarTexto(String texto, String campo) throws ValidacionException{
		if(texto == null || texto.trim().isEmpty() || texto.length() < 3) {
			throw new ValidacionException ("El campo '" + campo + "' no puede estar vacio y debe de tener al menos 3 caracteres. ");
		}
	}
	public static void validarPrecio(double precio) throws ValidacionException{
		if(precio <= 0) {
			throw new ValidacionException("El precio debe de ser un numero mayor a 0");
		}
	}
	public static void validarStock(int stock) throws ValidacionException{
		if(stock < 0) {
			throw new ValidacionException("El numero de stock tiene que ser un numero mayor o igual a 0");
		}
	}
}
