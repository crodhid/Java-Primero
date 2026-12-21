package prPrac2;

import java.util.Scanner;

public class Ejercicio28 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num1, num2, contador = 0, resultado = 0;
		boolean estado = false;
		

		try (Scanner sc = new Scanner(System.in)){

			System.out.println("Dime el número y te contaré todos los números "
					+ "pares que haya entre estos");
			num1 = sc.nextInt();
			num2 = sc.nextInt();
			
			while (estado != true) {
				if (num2 > num1) {
					estado = true;
				}else {
					System.out.println("El primer número es mayor que el segundo " 
							+ "cambia el orden de estos");
					num1 = sc.nextInt();
					num2 = sc.nextInt();
				}
			}
		}
		
		while (num1 != num2) {
			if (num1 % 2 == 0) {
				resultado = resultado + num1;
				contador++;
				num1++;
			}else {
				num1++;
			}
		}
		
		System.out.println("Hay un total de " + contador +" números pares con un "
				+ "valor su suma de: " + resultado);

	}

}
