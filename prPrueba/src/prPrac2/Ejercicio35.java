package prPrac2;

import java.util.Scanner;

public class Ejercicio35 {

	public static void main(String[] args) {
		int a, b,  factc = 0, c, resultado;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Dime los dos números y te diré el valor de su combinatorio");
		a = sc.nextInt();
		b = sc.nextInt();
		
		if ((a<b) || (a<0) || (b < 0)) {
			System.out.println("Datos incorrectos");
		}
		
		
		c = a-b;
		
		//Factorial de a
		for (int i = a-1; i > 0; i--) {
			a = a * i;
		}
		
		//Factorial de b
		for (int i = b-1; i > 0; i--) {
			b = b*i;
		}
		//Factorial de a-b
		for (int i = c-1; i > 0; i--) {
			c = c*i;
		}
		
		resultado = (a) / (b * c);
		
		System.out.println("El combinatorio de esos números es: " + resultado);
	}
}
