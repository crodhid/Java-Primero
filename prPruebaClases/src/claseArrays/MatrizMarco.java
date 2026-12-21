package claseArrays;

import java.util.Arrays;

public class MatrizMarco {

	public static void main(String[] args) {
	char [][] matriz = new char [10][30];
		
		Arrays.fill(matriz[0], '*' );
		
		Arrays.fill(matriz[matriz.length-1], '*');
		
		for (int fila = 1; fila < matriz.length-1; fila++) {
			for (int columna = 0; columna < matriz[fila].length; columna++) {
				if (columna == 0 || columna == matriz[fila].length-1) {
					matriz[fila][columna] = '*';
				}else {
					matriz[fila][columna] = '-';
				}
			}
		}
		

		for (int fila = 0; fila < matriz.length; fila++) {
			for (int columna = 0; columna < matriz[fila].length; columna++) {
				System.out.print(matriz[fila][columna]);
				}
			System.out.println();
			}
		
		
		}
		
	
}
