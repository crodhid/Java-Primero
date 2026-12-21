package prPrac2;

import java.util.Scanner;

public class Ejercicio30 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num1,num2, aux;
		boolean estado = true;

		try (Scanner sc = new Scanner(System.in)){

			System.out.println("Dime los dos números y te dire los"
					+ "múltiplos de 3 que hay entre estos dos");
			num1 = sc.nextInt();
			num2 = sc.nextInt();

			if (num1 > num2) {
				aux = num2;
				num2 = num1;
				num1 = aux;
			}
			
		} 

		System.out.print("Los múltiplos de 3 son: ");
		
		while (num1 <= num2) {
			if ((num1 % 3 == 0) ) {
				if (estado) {
					System.out.print(num1 + " ");
				}
				estado = !estado;
			}
			num1++;
		}
		
	}

}
