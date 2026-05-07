package ejercicio11;

import java.util.Scanner;
 
public class ejercicio11 {

	static boolean repetir = true;
	
	static Scanner entrada = new Scanner (System.in);
	
	static float saldo = 0;
	
	static int opciones = 0;
	
	static char caracter = ' ';
	
	public static void main(String[] args) {
		
		do {

			mostrarMenu();
			
			switch (opciones) {
			case 1: 
				
				verSaldo();
				
				break;
			
			case 2:
				
				depositarDinero();
				
			break;
			
            case 3:
				
	            retirarDinero();
				
	        break; 
	        
            case 4:    
	        
            	repetir = false;
            	
			break;
					
			default:
				
				System.err.println("Error!!😡");
				
			break;
			}
		} while (repetir);
	}
	public static void mostrarMenu() {
		
	    System.out.println("--- 💳BANCO💵 ---");
		
	    System.out.println("Selecciona una opcion.");
		System.out.println("1. Ver Saldo 💰");
		System.out.println("2. Depositar Dinero 📥");
		System.out.println("3. Retirar Dinero📤");
		System.out.println("4. Salir 🚪🚶");
		
		opciones = entrada.nextInt();
		entrada.nextLine();
	}

	public static void retirarDinero() {
		
	float dineroRet = 0;
	do {
		System.out.println("Cuanto dinero queres retirar?");
	
	dineroRet = entrada.nextFloat();
	
	entrada.nextLine();
	
    if (dineroRet>saldo) {
    	
    	System.err.println("Error, Su saldo disponible es de $" + saldo);
    	
    }
    else if(dineroRet<=0) {
    	
    	System.err.println("Monto invalido.");
    	
    }
	} while (dineroRet>saldo || dineroRet<=0);

	saldo = saldo - dineroRet;
	
	System.out.println("Retiro exitoso!!");
	
    System.err.println("Ingrese caracter y presione Enter");
    
    caracter = entrada.next().charAt(0);
		
	}

	public static void verSaldo() {
		
    System.out.println("Tu saldo es de $"+ saldo);
	
    System.err.println("Ingrese opcion y presione Enter");
    
    caracter = entrada.next().charAt(0);
    
	}

	public static void depositarDinero() {
	
	float dineroIng = 0;
		
	System.out.println("Deposite un monto:");
	System.out.print("$");
	do {
		dineroIng = entrada.nextFloat();
		entrada.nextLine();
		
	if(dineroIng<=0) {
		
		System.err.println("Monto no valido.");
	}
		
	} while (dineroIng<=0);

    saldo += dineroIng;
    
    System.err.println("Ingrese opcion y presione Enter");
    
    caracter = entrada.next().charAt(0);
	
	}
}