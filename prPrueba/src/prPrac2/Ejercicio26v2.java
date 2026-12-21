package prPrac2;

import java.util.Scanner;

public class Ejercicio26v2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num1,contador = 0, resultado = 0;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Dime los dos números y les sumaré los pares menores a este");
		num1 = sc.nextInt();

		
		num1 = (num1 % 2 == 0)? num1-=2 : num1--;
		
		while (num1 > contador) {
			resultado += num1;
			num1 -= 2;
		}
		
		System.out.println(resultado);
	}

}
