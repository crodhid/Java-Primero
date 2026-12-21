package prPrac1;

import java.util.Scanner;

public class Ejercicio19 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int segundos, minutos, horas;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Dime los minutos y te digo cuantas horas y minutos son");
		segundos = sc.nextInt();
		
		minutos = segundos /60;
		segundos = segundos % 60;
		horas = minutos / 60;
		minutos = minutos % 60;
		
		System.out.println("El resultado es de" + horas + " horas " + minutos + " minutos "
				+ segundos + " segundos");
		
	}

}
