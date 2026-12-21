package prPrac2;

import java.util.Scanner;

public class Ejercicio25 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num1, num2, resultado = 0;

		try (Scanner sc = new Scanner(System.in)){

			System.out.println("Dime los dos números y les haré el cociente"
					+ "restandolos de forma sucesiva");
			num1 = sc.nextInt();
			num2 = sc.nextInt();

		} 

		while (num1 >= num2) {
			num1 = num1 - num2;
			resultado++;
		}
		
		System.out.println("El cociente de la división es: " + resultado + " "
				+ "y el resto de la división es: " + num1);
		
	}

}
