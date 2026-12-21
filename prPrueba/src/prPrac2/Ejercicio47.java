package prPrac2;

public class Ejercicio47 {

	public static void main(String[] args) {
		
		int contador = 0, total = 0, num;
		
		System.out.println("Programa que calcula cuantas veces que aparece 6 tirando un dado");
		
		do {
			num = (int) (Math.random()*6+1);
			
			if (num == 6) {
				total++;
			}
			contador++;
			
		} while (contador != 100);
		
		System.out.println("El número 6 ha salido un total de: " + total + " veces");
	}
}
