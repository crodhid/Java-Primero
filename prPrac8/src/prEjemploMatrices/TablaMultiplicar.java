package prEjemploMatrices;

public class TablaMultiplicar {

	public static void main(String[] args) {
		
		int [][] tabla = new int[10][11];
		
		for (int fila = 0; fila < tabla.length; fila++) {
			for (int columna = 0; columna < tabla[fila].length; columna++) {
				tabla[fila][columna] = (fila+1) * columna;
			}
		}
		
		
		//Recorrer la matriz para mostrarla en consola
				for (int fila = 0; fila < tabla.length; fila++) {
					System.out.print("Tabla del " + (fila + 1) + ": ");
					for (int columna = 0; columna < tabla[fila].length; columna++) {
						System.out.print(tabla[fila][columna] + " ");
					}//End bucle columnas
					System.out.println();
				}//End bucle filas
		
	}
	
}
