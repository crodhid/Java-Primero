package prPrac2;

import java.util.Scanner;

public class Ejercicio54 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num, primera = 0, ultima = 0, contador = 0;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Dime los números y te diré la primera y la última posición "
				+ "del número 12");
		num =sc.nextInt();
		
		while (num != 0) {
			contador++;
			if (num == 12 && primera == 0 ) {
				primera = contador;
			}
			
			if (num == 12 && primera != 0) {
				ultima = contador;
			}
			
			num = sc.nextInt();
		}
		
		
		
		System.out.println("La primera posición es: " + primera + " y la última posición es: " + ultima);
		
	}

}
