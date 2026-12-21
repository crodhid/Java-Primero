package prPrac1;

import java.util.Scanner;

public class Ejercicio12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		final double ss = 0.04, irpf = 0.07;
	
		double cobraHoras, horasTrabajadas, resultado, descuento;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Dime tus horas trabajadas y a cuanto cobras la hora respectivamente");
		horasTrabajadas = sc.nextDouble();
		cobraHoras = sc.nextDouble();
		
		resultado = (cobraHoras * horasTrabajadas) * (1 -(ss + irpf));
		
		
		System.out.println("Tu salario es de: " + resultado);
		
	}

}
