package prPrac2;

import java.util.Scanner;

public class Ejercicio31 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int min = Integer.MAX_VALUE, max = Integer.MIN_VALUE, numeros, contador = 0, num;
		Scanner sc = new Scanner(System.in);
		
			System.out.println("Dime cuántos números vas a introducir.");
			numeros = sc.nextInt();
			
		

		
		System.out.println("Dime los números y te diré cual es el más chico "
				+ "y cual es el más grande");
		while (contador != numeros) {
			num = sc.nextInt();
			if (num < min) {
				min = num;}
			if (num > max) {
				max = num;;
			}
			contador++;
		}
		
		System.out.println("El mínimo es: " + min + " y el máximo es: " + max);
		
	}

}
