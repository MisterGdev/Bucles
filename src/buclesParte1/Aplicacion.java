package buclesParte1;

import java.util.Scanner;

public class Aplicacion {
	
	public Aplicacion() {
		//menu();
		//esPrimo(8);
		comprobarContrasenia("");
	}
	
	public void menu() {
		Scanner teclado = new Scanner(System.in);
		int opcion;
		
		do { 
		System.out.println("Introduce un número del 1 al 3 para elegir que hacer:");
		System.out.println("1.) Sacar la tabla de multiplicar de un número.");
		System.out.println("2.) Dividir.");
		System.out.println("3.) Cuenta atrás de un número positivo.");
		System.out.println("4.) ¿El número es primo?.");
		System.out.println("0.) Salir del programa.");
		
		opcion = teclado.nextInt();
		
		switch(opcion) {
		
		case 1:
			System.out.println("Introduce un número para sacar su tabla de multiplicar.");
			int numeroMultiplicar = teclado.nextInt();
			mostrarTablaMultiplicar(numeroMultiplicar);
			break;
		case 2:
			System.out.println("Introduce el dividendo:");
			int dividendo = teclado.nextInt();
			System.out.println("Introduce el divisor:");
			int divisor = teclado.nextInt();
			dividir(dividendo, divisor);
			break;
		case 3:
			System.out.println("Introduce un número positivo.");
			int contador = teclado.nextInt();
			cuentaAtras(contador);
			break;
		case 4:
			System.out.println("Introduce un número para saber si es primo.");
			int primo = teclado.nextInt();
			esPrimo(primo);
			break;
		default:
			System.out.println("Programa finalizado.");
		}
	} while (opcion >= 1 && opcion <= 3);
	}
	
	//BUCLE WHILE
	public static void mostrarTablaMultiplicar(int numero) {
		int multiplicador = 0;
		
		while(multiplicador <= 10) {
			System.out.println(numero * multiplicador);
			multiplicador++; //multiplicador = multiplicador + 1;
		}
	}
	
	public double dividir(double dividendo, double divisor) {
		double cociente = 0;
		double resta = dividendo;
		while((dividendo - divisor) >= 0) {
			System.out.println(dividendo - divisor);
			dividendo = (dividendo - divisor);
			cociente++;
			System.out.println(cociente);
		}
		return cociente;
	}
	
	public int cuentaAtras(int contador) {
		while(contador > 0) {
			System.out.println(contador);
			contador--;
		}
		return contador;
	}
	
	/*public void esPrimo(int numero) {
		int primo = numero;
		int modulo = numero - 1;
		int resultado = numero % modulo;
		
		
		while(modulo > 1) {
			if(resultado == 0) {
				System.out.println("No es primo");
			} else {
				System.out.println(primo + " es un número primo.");
			}
			modulo--; 
		} 
	}*/
	
	public static boolean esPrimo(int numero) {
		boolean esPrimo = true;
		int contador = numero - 1;
		while(contador > 1) {
			if(numero % contador == 0)
				esPrimo = false;
			contador --;
		}
		return esPrimo;
	}
	
	public void comprobarContrasenia(String password) {
		String contrasenia = "hola";
		int intento = 0;
		Scanner passwordTeclado = new Scanner(System.in);
		
		while(password != contrasenia) {
			intento ++;
			System.out.println("Introduce la contraseña de nuevo.");
			password = passwordTeclado.next();
		}
		if(passwordTeclado.next().equals(contrasenia)) {
			System.out.println("Contraseña correcta, te han hecho falta " + intento + " intentos.");
		}
	}
	
	/*public void factorial(int numero) {
		int contador = numero - 1;
		
		while (contador >1) {
			
			contador * numero;
		}
	}*/

	public static void main(String[] args) {
		Aplicacion app = new Aplicacion();
	}

}
