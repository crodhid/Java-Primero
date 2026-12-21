package prPrac2;

public class Ejercicio48 {

	public static void main(String[] args) {
		
		int num1, num2, contador = 0, total = 0;
		
		System.out.println("Programa que calcula tirando dos dados si sumandolos dan 10");
		
		do {
			
			num1 = (int) (Math.random()*6+1);
			num2 = (int) (Math.random()*6+1);
			if (num1 + num2 == 10) {
				total++;
			}
			contador++;
		} while (contador != 100);
		
		
		System.out.println("El número 10 ha salido un total de: " + total + " veces");
	}
}
