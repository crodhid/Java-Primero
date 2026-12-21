package prPrac2;

import java.util.Scanner;

public class Ejercicio13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num1, operacion;
		
		boolean estado = false;
		
		try (Scanner sc = new Scanner(System.in);){
			
			System.out.println("Dime un número del 1 al 3 para saber que operación quieres hacer:"
					+ " 1: Cuadrado del número"
					+ " 2: Cubo del número"
					+ " 3: Raíz cuadradada del número");
			operacion = sc.nextInt();
			
			do {
				
				if ((operacion >= 1) && (operacion <= 3)) {
					estado = true;
				}else {
					System.out.println("Introduce el valor de nuevo este es erróneo");
					operacion = sc.nextInt();
				}
				
			System.out.println("Dime el valor al que quieres hacerle la operación");
				num1 = sc.nextInt();
			} while (estado != true);
			
		} 
		
		switch (operacion) {
		case 1:
			System.out.println("El resultado es: " + Math.pow(num1, 2));
			break;
		case 2:
			System.out.println("El resultado es: " + Math.pow(num1, 3));
			break;
		case 3:
			if (num1 > 0) {
				System.out.println("El resultado es: " + Math.sqrt(num1));
			}else {
				System.out.println("El número es negativo no se le puede calcular la "
						+ "raíz cuadrada");
			}
			
		default:
			break;
		}
		
	}

}
