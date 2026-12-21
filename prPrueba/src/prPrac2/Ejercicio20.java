package prPrac2;

import java.util.Scanner;

public class Ejercicio20 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num, contador = 0, resultado = 1;
		
		
		try (Scanner sc = new Scanner(System.in);){
			
			System.out.println("Dime el número al cual le quieres hacer el calculo");
			num = sc.nextInt();
		} 
		
		do {
			contador ++;
			resultado = resultado + (1/contador);
			
		} while (contador != num);
		
		System.out.println("El resultado de tu cálculo es de: " + resultado);
	}

}
