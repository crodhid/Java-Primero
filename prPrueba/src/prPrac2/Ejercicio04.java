package prPrac2;

import java.util.Scanner;

public class Ejercicio04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num1;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Dime el número y te diré si es mayor igual o menor que cero");
		num1 = sc.nextInt();
		
		if (num1 > 0) {
			System.out.println("Es mayor que 0");
		}else if (num1 < 0) {
			System.out.println("Es menor que 0");
		}else {
			System.out.println("Es igual a 0");
		}
		
		
	}

}
