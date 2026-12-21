package prPrac1;

import java.util.Scanner;

public class Ejercicio15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		double base, altura, resultado;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Dime la base y la altura del triángulo y te digo su superficie");
		base = sc.nextDouble();
		altura = sc.nextDouble();
		
		resultado = base * altura / 2;
		
		System.out.println("La superficie es: " + resultado);
	}

}
