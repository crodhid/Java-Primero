package prPrac2;

import java.util.Locale;
import java.util.Scanner;

public class Ejercicio11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		double num;



		try (Scanner sc = new Scanner(System.in);) {
			sc.useLocale(Locale.US);
			System.out.println("Dime el número y te diré si es un casi 0");
			num = sc.nextDouble();
		} 

		if (num == 0) {
			System.out.println("El número no es un casi cero");
		}else if ((num < 1) && (num > -1)) {
			System.out.println("El número es un casi cero");
		}else {
			System.out.println("El número no es un casi cero");
		}
		
	}

}
