package claseArrays;

import java.util.Arrays;

public class Ejemplo2 {

	public static void main(String[] args) {
		//-----------------------------------------------------------
		//PRUEBA DE LOS METODOS SORT Y PARALELLALSORT
		//-----------------------------------------------------------
		
		int [] x = {4,5,12,3,56,7,8,1,1,23,5,6,8};
		Arrays.sort(x,2,6);
		System.out.println(Arrays.toString(x));
		
		Arrays.sort(x);
		System.out.println(Arrays.toString(x));
		
		//-----------------------------------------------------------
		//PRUEBA DE BUSQUEDA BINARIA
		//TIENE QUE ESTAR ORDENADO SI NO ES IMPREDECIBLE
		//SI NO ESTA EL NUMERO QUE QUIERO SALE RESULTADO NEGATIVO
		//SI HAY NUMEROS REPETIDOS TE DA UNA POSICION ALEATORIA DE ELLOS, NO TIENE QUE SER EL PRIMERO
		//-----------------------------------------------------------
		
		int [] datos = {1,2,3,4,5,6,7,8,9,10};
		int index = Arrays.binarySearch(datos, 7);
		System.out.println(index);
		
		
		
		
	}
	
}
