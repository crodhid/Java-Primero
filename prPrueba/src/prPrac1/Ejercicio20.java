package prPrac1;

import java.util.Scanner;

public class Ejercicio20 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		final int patasHormigas = 6, patasArañas = 8, patasCochinillas = 14;
		int hormigas, arañas, cochinillas, resultado;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Dime cuantas hormigas, arañas y cochinillas has capturado "
				+ "respectivamente y te diré cuantas patas en total tienes");
		hormigas = sc.nextInt();
		arañas = sc.nextInt();
		cochinillas = sc.nextInt();
		
		resultado = (hormigas * patasHormigas) + (arañas * patasArañas) + (cochinillas * patasCochinillas); 
		
		System.out.println("El número total de patas que tienes es de: " + resultado);
	}

}
