package prEjemploMatrices;

import java.util.Arrays;

public class Ejemplo1 {

	public static void main(String[] args) {
		//Definir una matriz de 6 filas y 8 columnas de tipo etnero
		int [][] miMatriz = new int [6][8];
		
		for (int fila = 0; fila < miMatriz.length; fila++) {
			for (int columna = 0; columna < miMatriz[fila].length; columna++) {
				miMatriz[fila][columna] = (int) (Math.random()*100+1);
			}//End bucle columnas
		}//End bucle filas
	
		
		//Recorrer la matriz para mostrarla en consola
		for (int fila = 0; fila < miMatriz.length; fila++) {
			for (int columna = 0; columna < miMatriz[fila].length; columna++) {
				System.out.print(miMatriz[fila][columna] + ", ");
			}//End bucle columnas
			System.out.println();
		}//End bucle filas
		
		
	}
	
}
