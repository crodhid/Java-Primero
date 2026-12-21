package prEjemploMatrices;

import java.util.Scanner;

public class Ejemplo2 {

	public static void main(String[] args) {
		
		int [][] matriz;
		int cont = 0;
		int num;
		Scanner sc = new Scanner(System.in);
		System.out.println("Dime el tamaño de la matriz.");
		num = sc.nextInt();
		matriz = new int [num][num];
		
		for (int fila = 0; fila < matriz.length; fila++) {
			for (int columna = 0; columna < matriz[fila].length; columna++) {
				if (cont == columna && cont == fila) {
					matriz[fila][columna] = 1;
					cont++;
				}else {
					matriz[fila][columna]= (int) (Math.random()*100+1);
				}
			}
		}
		
		//Recorrer la matriz para mostrarla en consola
		for (int fila = 0; fila < matriz.length; fila++) {
			for (int columna = 0; columna < matriz[fila].length; columna++) {
				System.out.print(matriz[fila][columna] + " ");
			}//End bucle columnas
			System.out.println();
		}//End bucle filas
		
		
		
	}
}
