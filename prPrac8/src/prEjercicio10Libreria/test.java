package prEjercicio10Libreria;

import java.util.Scanner;

public class test {

	public static void main(String[] args) {
		
		LibreriaObjetos array = new LibreriaObjetos(10);
		
		Scanner sc = new Scanner(System.in);
		array.cargaTeclado(sc);
		
//		array.cargaAleatoria();
		
		System.out.println(array);
		System.out.println(array.numMaximo());
		
//		array.insertaPosicion(2, 14);
//		System.out.println(array);
		
//		array.borrarPosicion(10);
		
		array.borrarPrimeraOcurrencia(10);
		System.out.println(array);
		
	}
}
