package prPrac2;

import java.util.Scanner;

public class Ejercicio42 {

	public static void main(String[] args) {
	
		int numero, contador = 1, resultado = 0;
		Scanner sc = new Scanner(System.in);
		System.out.println("Dime el número y te diré si es primo o no");
		numero = sc.nextInt();
		
		while (numero >= contador && resultado != 3) {
			
			if (numero % contador == 0) {
				resultado++;
			}
			contador++;
			
		}
		
		System.out.println((resultado == 2? "El número es primo":"El número no es primo"));
	}
}
