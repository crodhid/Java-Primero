package prPrac1;

import java.util.Scanner;

public class Ejercicio07 {

	public static void main(String[] args) {
		
		final double naranjas = 1.25, limones = 1.90;
		
		double kgNaranjas, kgLimones, resultado;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Dime los kilos de naranjas y limones que has vendido (puedes usar "
				+ "decimales) + "
				+ "y te dire los beneficios que has tenido. (Introduce los datos en el mismo"
				+ "orden que te he puesto)");
		
		kgNaranjas = sc.nextDouble();
		kgLimones = sc.nextDouble();
		
		resultado = (naranjas * kgNaranjas) + (limones * kgLimones);
		
		System.out.println("Tus beneficios son: " + resultado
				);
	}
}
