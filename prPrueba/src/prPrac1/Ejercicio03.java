package prPrac1;

import java.util.Scanner;

public class Ejercicio03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		double num1, num2, num3;
		double media;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Dime 3 números y te haré la media aritmética.");
		num1 = sc.nextDouble();
		num2 = sc.nextDouble();
		num3 = sc.nextDouble();
		
		media = (num1 + num2 + num3) / 3;
		
		System.out.println("La media de esos numeros es de: " + media);
	}

}
