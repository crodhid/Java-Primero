package prPrac2;

import java.util.Scanner;

public class Ejercicio36 {

	public static void main(String[] args) {
		int pos = 0, neg = 0, num;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Ve introduciendo valores y al final te diré cuantos"
				+ "positivos o negativos tienes, el programa finaliza"
				+ "cuando pones 0");
		num = sc.nextInt();
		
		while (num != 0) {
			if (num<0 ) {
				neg++;
			}else {
				pos++;
			}
			num = sc.nextInt();
		}
		
		System.out.println("Has puesto " + pos + " números positivos y " 
		+ neg +" números negativos"); 
	}
}
