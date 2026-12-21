package prPrac2;

import java.util.Scanner;

public class Ejercicio07 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Dime el número y te diré si es par o impar");
		num = sc.nextInt();
		
		if ((num == 0) || (num % 2 == 0)) {
			System.out.println("El número introducido es par");
		}else {
			System.out.println("El número introducido es impar");
		}
		
	}

}
