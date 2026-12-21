package prPrac1;

import java.util.Scanner;

public class Ejercicio13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int segundos, minutos;

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Dime los segundos y te diré los minutos y segundos");
		segundos = sc.nextInt();
		
		minutos = segundos /60;
		segundos = segundos % 60;
		
		System.out.println("Hay " + minutos + " minutos y "+ segundos + " segundos");
		
	}

}
