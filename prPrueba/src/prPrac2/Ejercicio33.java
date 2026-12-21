package prPrac2;

import java.util.Scanner;

public class Ejercicio33 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int numero, potencia;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Dime el número y la potencia y te diré los resultados respectivamente.");
		numero = sc.nextInt();
		potencia = sc.nextInt();
		
		for (int contador = 0; contador <= potencia ; contador++) {
			
			System.out.println(numero + " ^ " + contador + " = " + (int)Math.pow(numero, contador));
			
		}
		
		
		
	}

}
