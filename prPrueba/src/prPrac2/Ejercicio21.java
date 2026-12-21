package prPrac2;

import java.util.Scanner;

public class Ejercicio21 {

	public static void main(String[] args) {
		
		int num1, contador = 0;
		
		try (Scanner sc = new Scanner(System.in);){
			
			System.out.println("Dime el número y te diré su tabla de multiplicar hasta 10");
			num1 = sc.nextInt();
		} 
		
		do {
			System.out.println(num1 + " * " + contador + " = " + num1*contador);
			contador++;
		} while (contador <= 10);
		
	}
}
