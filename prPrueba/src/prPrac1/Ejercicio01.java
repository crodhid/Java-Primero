package prPrac1;

import java.util.Scanner;

public class Ejercicio01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int edad;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Dime la edad que tienes y te digo la que tendrás el año que viene");
		edad = sc.nextInt();
		
		edad++;
	
		System.out.println("Tu edad el año que viene será: " + edad);
		
	}
	
	

}
