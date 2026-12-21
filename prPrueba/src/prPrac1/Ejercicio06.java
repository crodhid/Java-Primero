package prPrac1;

import java.util.Scanner;

public class Ejercicio06 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int edad;
		Scanner sc = new Scanner(System.in);
		System.out.println("Dime tu edad y te digo si eres mayor de edad o no");
		edad = sc.nextInt();
		
		System.out.println(edad>=18 ? "Eres mayor de edad" : "Eres menor de edad");
		
		
	}

}
