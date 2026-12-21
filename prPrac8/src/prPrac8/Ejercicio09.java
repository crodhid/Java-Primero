package prPrac8;

public class Ejercicio09 {

	public static void main(String[] args) {
		
		int [] arrayPrincipal = new int [15];
		int aux = 0 , contador = arrayPrincipal.length -1, j = 0;
		
		/*Relleno el array*/
		for (int i = 0; i < arrayPrincipal.length; i++) {
			arrayPrincipal[i] = (int) (Math.random()*100+1);
			System.out.print(arrayPrincipal[i] + " ");
		}
		
		
		System.out.println("Array invertido------------------------------");
		/*Lo recorro hasta la mitad  cambiando datos
		 * gracias a la variable contador que coge valores del final y j que 
		 * coge los primeros*/
			do {
				aux = arrayPrincipal[contador];
			arrayPrincipal[contador] = arrayPrincipal[j];
			arrayPrincipal[j] = aux;
			contador--;
			j++;
			} while ((contador > (arrayPrincipal.length / 2)-1));
			
		/**/
		for (int i = 0; i < arrayPrincipal.length; i++) {
			System.out.print(arrayPrincipal[i] + " ");
		}
		
	}
}
