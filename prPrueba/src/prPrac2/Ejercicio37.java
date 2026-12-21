package prPrac2;

import java.util.Scanner;

public class Ejercicio37 {

	public static void main(String[] args) {
		int num, resultado = 0, contador = 0;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Ve introduciendo números y les haré la media aritmética"
				+ "al valor absoluto de los números introducidos");
		num = sc.nextInt();
		
		while (num != 0) {
			resultado += num;
			contador++;
		}
		
		resultado = Math.abs(resultado) / contador;
		
		System.out.println("La media aritmética es: " + resultado);
	}
}
