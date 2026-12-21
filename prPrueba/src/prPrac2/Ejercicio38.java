package prPrac2;

import java.util.Scanner;

public class Ejercicio38 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		char operacion;
		int num, resultado;
		
		Scanner sc = new Scanner(System.in);
		
		
		
		
		do {
			System.out.println("Introduce el carácter \nF: Calculará el factorial.\n"
					+ "R: Calculará la raíz cuadrada de un número si es positivo y si es negativo, dará un\n"
					+ "mensaje de error.\n"
					+ "C: Calculará el cuadrado de un número.\n"
					+ "T: Finalizará el algoritmo.");
			operacion = sc.next().charAt(0);
			System.out.print("Número: ");
			num = sc.nextInt();
			
			switch (operacion) {
			case 'R':
				if (num > 0) {
					System.out.println("La raíz cuadrada del número es: " + Math.sqrt(num));
				}else {
					System.out.println("Número introducido menor que 0");
				}
				break;
			case 'F':
				resultado = num;
				for (int i = num -1; i > 0; i--) {
					resultado = resultado *i;
				}
				System.out.println("El factorial del número es: " + resultado);
				break;
			case 'C':
				System.out.println("El cuadrado del número es: " + Math.pow(num, 2));
				break;
			case 'T':
				System.out.println("Programa finalizado");
				break;
			default:
				System.out.println("Carácter introducido erróneo o minúscula");
				break;
			}
			
		} while (operacion != 'T');
			
			
		
		
	}

}
