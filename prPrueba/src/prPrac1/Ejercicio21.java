package prPrac1;

import java.util.Scanner;

public class Ejercicio21 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		final double precioInfantil = 15.50, precioAdultos = 20;
		
		int infantiles, adultos;
		double resultado;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Dime las entradas de adultos e infantiles que"
				+ " quieres comprar respectivamente");
		infantiles = sc.nextInt();
		adultos = sc.nextInt();
		
		resultado = (infantiles * precioInfantil) + (adultos * precioAdultos);
		
		System.out.println("Tienes que pagar: " + ((resultado>100)? resultado * 0.95 :  resultado ));
		
		
		
	}

}
