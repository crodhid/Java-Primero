package prPrac2;

import java.util.Scanner;

public class Ejercicio24 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num1, num2, contador = 0, resultado = 0;
		
		try (Scanner sc = new Scanner(System.in)){
			
			System.out.println("Dime los dos números y les haré el producto"
					+ "sumandolos de forma sucesiva");
			num1 = sc.nextInt();
			num2 = sc.nextInt();
			
		} 
		
		while (contador != num2) {
			resultado +=  num1;
			contador++;
		}
		
		System.out.println("El resultado es: " + resultado);
		
	}

}
