package prPrac2;

import java.util.Scanner;

public class Ejercicio22 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num1, resultado = 0, contador = 0;
		
		
		Scanner sc = new Scanner(System.in);
			
			System.out.println("Dime números y te haré la media aritmética hasta q pongas el número"
					+ "0 y se acaba el programa");
			num1 = sc.nextInt();
			
			
		while (num1 != 0) {
			resultado += num1;
			contador++;
			num1 = sc.nextInt();
		}
		
		try {
			System.out.println("La media aritmética de todos esos números es: " + resultado/contador);
		} catch (ArithmeticException e) {
			System.out.println("Número 0 introducido, no se puede dividir nada entre 0");
		}
		
		
		sc.close();
	}

}
