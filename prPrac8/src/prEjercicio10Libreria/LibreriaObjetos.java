package prEjercicio10Libreria;

import java.util.Arrays;
import java.util.Scanner;



/**
 * Librería con métodos de objeto para manejar arrays, el array con el 
 * que trabajaremos será variable de instancia.
 * 
 * Esta librería incluirá los siguientes métodos:
 *    - Carga de datos de teclado
 *    - Carga de datos aleatoria
 *    - toString
 *    - Elemento máximo del array
 *    - Elemento mínimo del array
 *    - Suma de los elementos del array
 *    - Métodos de búsqueda (lineal y dicotómica o binaria)
 *    - Métodos varios de ordenación (burbuja, selección, inserción y Shell)
 *    - Método que desordene el array
 *    - Método de insertar por posición
 *    - Método de borrar por posición
 *    - Método de borrar por elemento
 *    - Método para borrar todas las apariciones de un elemento
 * 
 * @author Cristian
 *
 */
public class LibreriaObjetos {


	/*Variables de clase*/
	private static final int TAMAÑO_DEFECTO = 10;
	/*Variables de instancia*/
	private int [] arrayPrincipal;


	/**
	 * Constructor
	 */
	public LibreriaObjetos(int tamaño) {
		this.arrayPrincipal = new int [tamaño];
	}

	/*Constructor por defecto*/
	public LibreriaObjetos() {
		this(TAMAÑO_DEFECTO); /*Esto hace una llamada al constructor anterior*/
	}




	public int[] getArrayPrincipal() {
		return arrayPrincipal;
	}

	public void setArrayPrincipal(int[] arrayPrincipal) {
		this.arrayPrincipal = arrayPrincipal;
	}

	public void cargaTeclado(Scanner sc) {

		for (int i = 0; i < arrayPrincipal.length; i++) {
			System.out.println("Dime el número que quieres introducir en la posición:" + (i+1));
			arrayPrincipal[i] = sc.nextInt();
		}
	}


	public void cargaAleatoria() {
		for (int i = 0; i < arrayPrincipal.length; i++) {
			arrayPrincipal[i] = (int) (Math.random()*100+1);
		}
	}


	@Override
	public String toString() {
		String cadena = "Array: " + arrayPrincipal[0];

		for (int i = 1; i < arrayPrincipal.length; i++) {
			cadena += ", " + arrayPrincipal[i]; /*Mi forma y le gusta a la seño*/
			//			cadena +=  arrayPrincipal[i] + (i==arrayPrincipal.length-1?"":", "); forma explicacion
		}

		return cadena;
	}

	/*Elemento máximo del array*/
	public int numMaximo() {
		int resultado = Integer.MIN_VALUE;
		for (int i = 0; i < arrayPrincipal.length; i++) {
			if (arrayPrincipal[i] > resultado) {
				resultado = arrayPrincipal[i];
			}
		}
		return resultado;
	}

	/*Elemento mínimo del array*/
	public int numMinimo() {
		int resultado = Integer.MAX_VALUE;
		for (int i = 0; i < arrayPrincipal.length; i++) {
			if (arrayPrincipal[i] < resultado) {
				resultado = arrayPrincipal[i];
			}
		}
		return resultado;
	}

	public int sumaElementos() {
		int suma = 0;
		for (int i = 0; i < arrayPrincipal.length; i++) {
			suma += arrayPrincipal[i];
		}
		return suma;
	}


	/*busqueda lineal
	 * no se hace responsable si el array no está ordenado*/
	public boolean busquedaLineal(int num) {
		int contador = 0;
		boolean estado = false;
		while (arrayPrincipal.length > contador && estado == false) {

			if (arrayPrincipal[contador] == num) {
				estado = true;
			}
			contador++;
		}
		return estado;
	}

	/*busqueda binaria*/
	public boolean busquedaBinaria(int num) {
		boolean estado = false;
		int contador = 0, mitad, primero = 0, ultimo = arrayPrincipal.length-1;
		while (primero <= ultimo && estado == false) {
			mitad = (primero + ultimo ) / 2;
			if (arrayPrincipal[mitad] == num) {
				estado = true;
			}else if (arrayPrincipal[mitad] < num) {
				primero+= mitad+1;
			}else {
				ultimo+=mitad-1;
			}
		}
		return estado;
	}

	public void insertaPosicion(int posicion, int numero) {

		if (posicion > 0 && posicion < arrayPrincipal.length-1) {
			int aux = arrayPrincipal[posicion-1], aux2 = 0;
			arrayPrincipal[posicion-1] = numero;
			for (int i = posicion; i < arrayPrincipal.length; i++) {
				aux2 = arrayPrincipal[i];
				arrayPrincipal[i] = aux;
				aux = aux2;
			}

			//			arrayPrincipal[posicion - 1] = numero;
			//			for (int i = arrayPrincipal.length-1; i >= posicion-1; i--) {
			//				arrayPrincipal[i] = arrayPrincipal[i-1];
			//			}
			//		}
		}
	}


	/* Borrar por posición */
	public void borrarPosicion(int posicion) {
		if (posicion < 0 || posicion > arrayPrincipal.length) {
			System.out.println("Posición inválida");
			return;
		}

		for (int i = posicion-1; i < arrayPrincipal.length - 1; i++) {
			arrayPrincipal[i] = arrayPrincipal[i + 1];
		}

		arrayPrincipal[arrayPrincipal.length - 1] = 0;
	}

	/*Borrar la primera ocurrencia de un elemento*/
	public void borrarPrimeraOcurrencia(int num) {
		int posicion = 0;
		for (int i = 0; i < arrayPrincipal.length; i++) {
			if (arrayPrincipal[i] == num) {
				posicion = i;
			}
		}
		if (posicion!= 0) {
			for (int j = posicion ; j < arrayPrincipal.length -1 ; j++) {
				arrayPrincipal[j] = arrayPrincipal[j+1]; 
			}
			arrayPrincipal[arrayPrincipal.length-1] = 0;
		}



	}


}
