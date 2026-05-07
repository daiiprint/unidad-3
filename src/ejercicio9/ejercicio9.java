package ejercicio9;

import java.util.Scanner;

public class ejercicio9 {

	static Scanner entrada = new Scanner(System.in);

	static int puntajeMax = 0;
	static boolean repetir = true;

	public static void main(String[] args) {
		mostrarMenu();

	}

	public static int validarIngreso (int puntajeIngr) {

		if (puntajeIngr > puntajeMax) {

			puntajeMax = puntajeIngr;

			System.out.println("Nuevo récord registrado!!");
		}
		 
		return puntajeIngr;
	}


	public static void mostrarMejorPuntaje() {

		
		System.out.println("El record actual es: " + puntajeMax);

	} 

	public static int registrarPuntaje() {

		System.out.println("Ingrese puntaje: ");
		int puntajeIngr = entrada.nextInt();

		return puntajeIngr;
	}

	public static void mostrarMenu() {

		

		int opcion = 0 ;
		
		do {
			System.out.println("---MENU---");
			System.out.println("Elija una opcion: (ingresa el numero 1, 2 o 3) ");
			System.out.println("1. Registrar puntaje");
			System.out.println("2. Mejor puntaje registrado");
			System.out.println("3. Salir");

			

			opcion = entrada.nextInt();

			switch (opcion) {

			case 1:
				
				registrarPuntaje();

				break;

			case 2:
				
				mostrarMejorPuntaje(puntaje);

				break;

			case 3:
				
				repetir = false;
				
				break;

			}

		} while (repetir);

	}
}