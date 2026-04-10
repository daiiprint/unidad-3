package ejercicio10;

import java.util.Scanner;

public class ejercicio10 {
	static String nomProducto;
	static double precioProducto;

	static Scanner entrada = new Scanner(System.in);

	public static void main(String[] args) {
		pedirDatos();
		imprimirEtiqueta(nomProducto, precioProducto);

	}

	private static void pedirDatos() {
	
		System.out.println("Ingrese nombre del producto: ");
		 nomProducto = entrada.nextLine();
		
		while (nomProducto.isBlank() ) {
		System.err.println("Error: No puede quedar vacío. Inténtelo de nuevo: ");
		nomProducto = entrada.nextLine();

		}
		System.out.println("Ingrese precio del producto: ");
		precioProducto = entrada.nextDouble();
	  
		while (precioProducto < 0 ) {
			System.err.println("Error: No puede ser negativo. Inténtelo de nuevo: ");
			precioProducto = entrada.nextDouble();
		}
	}

	private static void imprimirEtiqueta(String nomProducto, double precioProducto) {

		System.out.println("PRODUCTO: " + nomProducto);
		System.out.println("PRECIO: $" + precioProducto);
	}

}
