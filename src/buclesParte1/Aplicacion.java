package buclesParte1;

import java.util.Scanner;

public class Aplicacion {
	
	public Aplicacion() {
		//menu();
		esPrimo(8);
	}
	
	public void menu() {
		System.out.println("Introduce un número del 1 al 10 para elegir que hacer:");
		System.out.println("1.) Sacar la tabla de multiplicar de un número.");
		System.out.println("2.) Dividir.");
		System.out.println("3.) Cuenta atrás de un número positivo.");
		
		Scanner teclado = new Scanner(System.in);
		int opcion = teclado.nextInt();
		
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
		default:
			System.out.println("ERROR.");
		}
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
	
	public void esPrimo(int numero) {
		int primo = numero;
		int modulo = numero - 1;
		int resultado = numero % modulo;
		
		
		while(modulo > 1) {
			if(resultado == 0) {
				System.out.println("Es divisible por " + modulo);
			} else {
				System.out.println(primo + " es un número primo.");
			}
			modulo--; 
		}
	}

	public static void main(String[] args) {
		Aplicacion app = new Aplicacion();

	}

}
