package prPrac1;

import java.util.Scanner;

public class Ejercicio04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		double radio, longitud, area;
		
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println("Dime el radio y te calculo la longitud y el área: ");
		
		radio = sc.nextDouble();
		
		longitud = 2 * Math.PI * radio;
		area = Math.PI * Math.pow(radio, 2);
		
		System.out.println("La longitud es: " + longitud + " y el area es: " + area);
		
	}

}
