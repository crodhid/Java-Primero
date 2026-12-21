package prPrac2;

import java.util.Scanner;

public class Ejercicio41 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num1, num2;
		boolean estado = false;
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println("Dime los dos números el primero debe ser "
				+ "menor que el segundo.");
		num1 = sc.nextInt();
		num2 = sc.nextInt();
		
		while (estado != true) {
			if ((num1>num2) || (num1<0) || (num1> 50)|| (num2 <0) || (num2>50)) {
				System.out.println("Introduce los valores de nuevo cambiados de lado y tienen que ser mayores que"
						+ "0 y menores que 50");
				num1 = sc.nextInt();
				num2 = sc.nextInt();
			}else {
				estado = true;
			}
		}
		
		System.out.println(num1 + " " + num2);
		do {
			num1 += 5;
			num2 -= 2;
			System.out.println(num1 + " " + num2);
			
		} while (num1<=num2);
		
	}

}
