package prPrac1;

import java.util.Scanner;

public class Ejercicio02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int anioNac, anioAct, resta;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Dime en el siguiente orden los años que te voy a pedir, 1. Año de nacimiento +"
				+ "2. Año actual,  y te diré la edad que tienes.");
		
		anioNac = sc.nextInt();
		anioAct = sc.nextInt();
		
		resta = anioAct - anioNac;
		System.out.println("Tu edad actual es de: " + resta);
		
		
	}

}
