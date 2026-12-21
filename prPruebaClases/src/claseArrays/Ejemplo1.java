package claseArrays;

import java.util.Arrays;

/*	Clase de prueba de algunos de los métodos de la clase Arrays	*/
public class Ejemplo1 {

	public static void main(String[] args) {
		
		//-----------------------------------------------------------
		//PRUEBA DE LOS METODOS Y STRING Y DEEPTOSTRING
		//-----------------------------------------------------------
		
		
		//Crear un vector y una matriz
		int [] vector = {12,68,23,45,6,7,8,9};
		int [][] matriz = {{1,2,3,4,},{6,7,8,9}};
		
		//Mostrar los arrays
		System.out.println(Arrays.toString(vector));
		
		//Recorremos las filas y las vamos mostrando (matriz)
		for (int fila = 0; fila < matriz.length; fila++) {
			System.out.println(Arrays.toString(matriz[fila]));
		}
		
		//Forma de arrays buena
		System.out.println(Arrays.deepToString(matriz));
		
		
		//-----------------------------------------------------------
		//PRUEBA DEL MÉTODO FILL
		//-----------------------------------------------------------
		int [] valores = new int [20];
		Arrays.fill(valores, -1);
		System.out.println(Arrays.toString(valores));
		
		int [] valores2 = new int[20];
		Arrays.fill(valores2, 5,8,-1); //Del elemento 5 al 7 valdrán -1
		System.out.println(Arrays.toString(valores2));
		
		char [] valores3 = new char[12];
		Arrays.fill(valores3, 0,4,'A');
		Arrays.fill(valores3, 4,7,'B');
		Arrays.fill(valores3, 7,12,'X');
		System.out.println(Arrays.toString(valores3));
		
	}
	
}
