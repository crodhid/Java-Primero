package prPrac2;

import java.util.Scanner;

public class Ejercicio32 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int numero, min = Integer.MAX_VALUE, max = Integer.MIN_VALUE;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Dime números y te diré el máximo y mínimo, se "
				+ "acabará cuando escribas 0");
		
		numero = sc.nextInt();
		
		if (numero == 0) {
				min = 0;
				max = 0;
			}
		while (numero != 0) {
			
			
			if (numero < min) {
				min = numero;
			}if (numero > max) {
				max = numero;
						}
			System.out.println("Dime el siguiente valor");
			numero = sc.nextInt();
		}
		
		System.out.println("El máximo es: " + max + " y el mínimo es: " + min);
	}

}
