package prEjercicio10Libreria;

import java.util.Scanner;

public class LibreriaClases {

	public static void cargaTeclado(int [] array, Scanner sc) {
		
		for (int i = 0; i < array.length; i++) {
			for (int j = 0; j < array.length; j++) {
				System.out.println("Introduce el número de la posición: " + (i+1));
				array[i] = sc.nextInt();
			}
		}
	}

	public static void cargaAleatoria(int [] array) {
		for (int i = 0; i < array.length; i++) {
			array[i] = (int)(Math.random()*100+1);
		}
	}
	
	public static String toString(int [] array) {
		String cadena ="";
		for (int i = 0; i < array.length; i++) {
			cadena += "Posición: " + (i+1) + "número: " + array[i];
		}
		return cadena;
	}
	
}
