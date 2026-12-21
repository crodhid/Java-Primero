package prExamenEstructuras;

import java.util.Scanner;

public class Ejercicio03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		final double gas95= 1.45, gas98 = 1.65, diesel = 1.40, dieselPlus = 1.50;
	
		double resultado = 0, totalDinero = 0;
		int litros, tipo = 0, totalLitros = 0;
		char respuesta = ' ';
		Scanner sc = new Scanner(System.in);
		
		
		
		
		do {
			System.out.println("Introduce los litros a repostar");
		litros = sc.nextInt();
			if (litros < 0) {
				System.out.println("Cantidad inválida. No se puede respotar un valor negativo o cero");
			}else {
				
			
			
			System.out.println("=== Tipos de combustible ==="
					+ "\n1. Gasolina 95 (1.45 €/L) "
					+ "\n2. Gasolina 98 (1.65 € /L) "
					+ "\n3. Diesel (1.4 €/L)"
					+ "\n4. Diesel plus (1.5 €/L)"
					+ "\nElige tipo de combustibl (1-4)");
			tipo = sc.nextInt();
			if (tipo <0 || tipo > 4) {
				System.out.println("Tipo de combustible no válido. Se cancela el repostaje");
			}else {
				switch (tipo) {
				case 1:
					resultado = litros*gas95;
					System.out.println("Importe a pagar: " + resultado+ "€");
					break;
				case 2: 
					resultado = litros*gas98;
					System.out.println("Importe a pagar: " + resultado+ "€");
					break;
				case 3:
					resultado = litros*diesel;
					System.out.println("Importe a pagar: " + resultado+ "€");
					break;
				case 4:
					resultado = litros * dieselPlus;
					System.out.println("Importe a pagar: " + resultado+ "€");
				default:
					break;
				}
				totalDinero += resultado;
				totalLitros += litros;
			}
			
			}
			System.out.println("¿Desea atender a otro vehículo?");
			respuesta = sc.next().charAt(0);
			
		} while (respuesta == 's');
		
		System.out.println("Fin del servicio"
				+ "\nTotal de litros vendidos: " + totalLitros + " L"
				+ "\nTotal recaudado: " + totalDinero + "€");
	}

}
