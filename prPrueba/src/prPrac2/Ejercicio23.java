package prPrac2;

import java.util.Scanner;

public class Ejercicio23 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num1, num2, resultado = 0;
		boolean estado = false;

		try (Scanner sc = new Scanner(System.in);){

			System.out.println("Dime los dos números y te haré la suma de todos los números que hay entre los "
					+ "dos que me digas");
			num1 = sc.nextInt();
			num2 = sc.nextInt();

			do {

				if (num1<num2) {
					estado = true;
				}else {
					System.out.println("El segundo número introducido es más grande que el primero, "
							+ "cambiales el orden");
					num1 = sc.nextInt();
					num2 = sc.nextInt();
				}
			} while (estado != true);	
		} 

		
		while (num1 != num2+1) {
			resultado = resultado + num1;
			num1++;
		}
		
		System.out.println("El resultado es: " + resultado);
		
	}

}
