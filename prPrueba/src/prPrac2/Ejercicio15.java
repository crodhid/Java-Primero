package prPrac2;

import java.util.Scanner;

public class Ejercicio15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num1, num2, num3;
		
		try (Scanner sc = new Scanner(System.in);){
			
			System.out.println("Dime los 3 números y te los mostraré en orden");
			num1 = sc.nextInt();
			num2 = sc.nextInt();
			num3 = sc.nextInt();
			
		}
		
		if ((num1 > num2) && (num1 > num3) && (num2 > num3)) {
			System.out.println("El orden de tus números es: " + num1 + " " + num2 + " " + num3);
		}else if ((num1 > num2) && (num1 > num3) && (num3 > num2)) {
			System.out.println("El orden de tus números es: " + num1 + " " + num3+ " " + num2);
		}else if ((num2 > num1) && (num2 > num3) && (num3 > num1)) {
			System.out.println("El orden de tus números es: " + num2 + " " + num3+ " " + num1);
		}else if ((num2 > num1) && (num2 > num3) && (num1 > num3)) {
			System.out.println("El orden de tus números es: " + num2 + " " + num1+ " " + num3);
		}else if ((num3 > num1) && (num3 > num2) && (num2 > num1)) {
			System.out.println("El orden de tus números es: " + num3 + " " + num2+ " " + num1);
		}else {
			System.out.println("El orden de tus números es: " + num3 + " " + num1+ " " + num2);
		}
		
	}

}
