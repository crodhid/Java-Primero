package prPrac8;

public class Ejercicio13 {

	public static void main(String[] args) {
		
		int [][] matriz = new int[3][6];
		matriz[0][1] = 30;
		matriz[0][2] = 2;
		matriz[0][5] = 5;
		matriz[1][0] = 75;
		matriz[2][2] = -2;
		matriz[2][3] = 9;
		matriz[2][5] = 11;
	
		for (int filas = 0; filas < matriz.length; filas++) {
			for (int columnas = 0; columnas < matriz[filas].length; columnas++) {
				System.out.print(matriz[filas][columnas] + " ");
			}
			System.out.println();
		}
		
	}
	
}
