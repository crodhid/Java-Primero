package prPrac1;

import java.util.Scanner;

public class Ejercicio17 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		double a, b,c,d , resultado;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Dime 4 números y haré unos calculos.");
		
		a = sc.nextDouble();
		b = sc.nextDouble();
		c = sc.nextDouble();
		d = sc.nextDouble();
		
		resultado = (Math.pow(a, b) + Math.pow(c, d)) * (Math.pow(a, c) + Math.pow(b, d));
		
	}

}
