package prPrac2;

import java.util.Scanner;

public class Ejercicio06 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num1, num2;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Introduce los dos números y te diré cual es mayor o si son iguales");
		
		num1 = sc.nextInt();
		num2 = sc.nextInt();
		
		if (num1 == num2) {
			System.out.println("Son iguales");
		}else if (num1 < num2) {
			System.out.println("El número: " + num2 + " es mayor que: " + num1);
		}else {
			System.out.println("El número: " + num1 + " es mayor que: "+ num2 );
		}
		
	}

}
