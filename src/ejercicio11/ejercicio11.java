package ejercicio11;

import java.util.Scanner;

public class ejercicio11 {
	
	static double saldoAct;
	static int dineroDepositado; 
	static double dineroRetirado;
	 
 static Scanner entrada = new Scanner(System.in);

	public static void main(String[] args) {
		
	 	verSaldo ();
	 	depositarDinero ();
	 	retirarDinero ();
	 	imprimirMenu();
	 	 
	}

   
	private static void verSaldo() {
		
	System.out.println("El saldo actual es: $"+ saldoAct);
	}
 
	private static void depositarDinero() {
		System.out.println("Cuanto dinero desea depositar?: ");
		dineroDepositado = entrada.nextInt();
	} 
 
	private static void retirarDinero() {
		System.out.println(,        "Cuanto dinero desea retirar?: ");
		dineroRetirado = entrada.nextDouble();
	}
 
	 private static void imprimirMenu() {
		 System.out.println("---MENU PRINCIPAL---");
		 System.out.println("1- Ver saldo actual 💰 ");
		 System.out.println("2- Depositar dinero 📥");
		 System.out.println("3- Retirar dinero 📤");
		 System.out.println("4- Salir del programa 🚪");
		System.out.println("Eliga una opcion.");
	}

}
