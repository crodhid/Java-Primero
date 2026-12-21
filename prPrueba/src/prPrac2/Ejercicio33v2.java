package prPrac2;

import java.util.Iterator;
import java.util.Scanner;

public class Ejercicio33v2 {

	public static void main(String[] args) {
		
		int base, exp, resultado = 1;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Dime la base y el exponente y te haré las potencias");
		base = sc.nextInt();
		exp = sc.nextInt();
		
		for (int i = 0; i <= exp; i++) {
			System.out.println(base + " ^ " + i + " = " + resultado);
			resultado = resultado * base;
		}
	}
}
