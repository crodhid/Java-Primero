package prPrac2;

import java.util.Scanner;

public class Ejercicio08 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num1, num2;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Introduce dos números y te diré si al dividir alguno o ambos entre el otro es "
				+ "resultado entero");
		num1 = sc.nextInt();
		num2 = sc.nextInt();
		
		if ((num1 % num2 == 0) && (num2 % num1 == 0)) {
			System.out.println("Ambos números divididos entre el otro su resultado es entero");
		}else if (num1 % num2 == 0) {
			System.out.println("El número: " + num1 + " dividido entre el número: " + num2 + " da "
					+ "resultado entero");
		}else {
			System.out.println("El número: " + num2 + " dividido entre el número: " + num1 + " da "
					+ "resultado entero");
		}
	}

}
