package prPrac2;

import java.util.Scanner;

public class Ejercicio26 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num1, contador = 0, resultado = 0;
		
		try (Scanner sc = new Scanner(System.in)){
			
			System.out.println("Dime el número y te haré la suma de todos los"
					+ "números pares que haya por debajo de este");
			num1 = sc.nextInt();
			
		} 
		
		while (contador != num1) {
			if (contador % 2 == 0) {
				resultado += contador;
				contador++;
			}else {
				contador++;
			}
		}
		
		System.out.println("La suma de los números pares comprendidos entre "
				+ "tu números escrito es: " + resultado);
		
	}

}
