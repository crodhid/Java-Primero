package prPrac2;

import java.util.Scanner;

public class Ejercicio10 {

	public static void main(String[] args) {
		int num1, num2, num3;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Dime los 3 valores y te diré cual es el mayor.");
		num1 = sc.nextInt();
		num2 = sc.nextInt();
		num3 = sc.nextInt();
		
		if ((num1 > num2) && (num1 > num3)) {
			System.out.println("El número: " + num1 + " es el mayor de todos");
		}else if ((num2 > num1) && (num2 > num3)) {
			System.out.println("El número: " + num2 + " es el mayor de todos");
		}else {
			System.out.println("El número: " + num3 + " es el mayor de todos");
		}
		
	}
}
