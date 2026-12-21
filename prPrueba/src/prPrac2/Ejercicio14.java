package prPrac2;

import java.util.Scanner;

public class Ejercicio14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a, b,c;
		
		try (Scanner sc = new Scanner(System.in);){
			System.out.println("Dime los 3 valores de los catetos del triángulo y te diré que tipo de"
					+ "triángulo es");
			a = sc.nextInt();
			b = sc.nextInt();
			c = sc.nextInt();
			
		} 
		
		if (a >= (b+c)) {
			System.out.println("No es un triángulo");
		}else if (Math.pow(a, 2) == (Math.pow(b, 2) + Math.pow(c, 2))) {
			System.out.println("Triángulo rectángulo");
		}else if (Math.pow(a, 2) > (Math.pow(b, 2) + Math.pow(c, 2))) {
			System.out.println("Triángulo obtusángulo");
		}else if (Math.pow(a, 2) > (Math.pow(b, 2) + Math.pow(c, 2))) {
			System.out.println("Triángulo acutángulo");
		}
		
	}

}
