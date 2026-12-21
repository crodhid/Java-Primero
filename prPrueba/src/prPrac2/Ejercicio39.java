package prPrac2;

public class Ejercicio39 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int contador1 = 1, contador2 = 0;

		do {
			while (contador2 != 10) {
				contador2++;
				System.out.println(contador1 + " * " + contador2 +" = " + contador1*contador2);
				
			}
			if (contador2 == 10) {
				contador1++;
				contador2=0;}
		} while (contador1 <= 10);

	}
}
