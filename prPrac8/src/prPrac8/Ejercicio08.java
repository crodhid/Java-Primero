package prPrac8;

public class Ejercicio08 {

	public static void main(String[] args) {
		/**
		 * Cree y cargue un array unidimensional de 12 elementos de tipo entero.
			 Recorra ese array metiendo en un segundo array todos aquellos elementos que sean pares y
			mayores que 25.
			 Muestre en pantalla el contenido de los dos arrays unidimensionales.
		 */

		int [] ejercicio8 = new int [12];
		int [] auxiliar;
		int contador = 0;

		/*Cargo el array principal y miro cuantos numeros cumplen la condicion para el
		 * segundo array*/
		for (int i = 0; i < ejercicio8.length; i++) {
			ejercicio8[i] = (int) (Math.random()*100+1);
			if (ejercicio8[i] %2 == 0 && ejercicio8[i] > 25 ) {
				contador++;
			}
			System.out.println(ejercicio8[i]);
		}

		/*Defino el segundo array con el contador de los numeros que hay 
		 cumpliendo esa condicion*/
		auxiliar = new int [contador];
		int j = 0;
		for (int i = 0; i < ejercicio8.length; i++) {
			if (ejercicio8[i] %2 == 0 && ejercicio8[i] > 25 ) {
				auxiliar[j] = ejercicio8[i];
				System.out.println("Array auxiliar: " + auxiliar[j]);
				j++;
			}
		}


	}
}
