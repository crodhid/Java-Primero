package prPrac1;

import java.util.Scanner;

public class Ejercicio05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		double a,b,c;

		Scanner sc = new Scanner(System.in);

		System.out.println("Dime los datos del triangulo y te calculare la hipotenusa;");
		a = sc.nextDouble();
		b = sc.nextDouble();

		c =  Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));

		System.out.println("El resultado de la hipotenusa es: " + c);

	}

}
