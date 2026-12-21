package prPrac2;

public class Ejercicio50 {

	public static void main(String[] args) {
		int contadorTotal = 0, contadorAtras = 3,num;
		
		System.out.println("Programa que para si caen 3 caras de la moneda de forma"
				+ "consecutiva");
		
		do {
			num = (int) (Math.random()*2+1);
			
			if (num == 1) {
				contadorAtras--;
				System.out.println("Cara");
			}else {
				contadorAtras = 3;
				System.out.println("Cruz");
			}
			contadorTotal ++;
			
		} while (contadorAtras != 0);
		
		System.out.println("Se han necesitado: " + contadorTotal + " monedas "
				+ "para que salga 3 veces cara");
	}
}
