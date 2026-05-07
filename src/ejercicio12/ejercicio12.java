package ejercicio12;

import java.util.Scanner;

public class ejercicio12 {
	
    static Scanner entrada = new Scanner (System.in);
    
	public static void main(String[] args) {

		System.out.println("Ingresa un numero para que se te devuelvan las migajas");
		
		double num1 = entrada.nextDouble();
		
	    double resultado = convertir (num1);
	    
	    System.out.println("Toma tus migajas: "+resultado);
	    
	}

	public static double convertir ( double numIngresado ) {

		int numInit = 0;
		
		numInit = (int)numIngresado;
		
		double resultado = numIngresado - (double)numInit;
		
		return resultado; 
	}
}