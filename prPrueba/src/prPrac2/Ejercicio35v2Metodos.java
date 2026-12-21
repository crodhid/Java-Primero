package prPrac2;

import java.util.Scanner;

public class Ejercicio35v2Metodos {


	public static void main(String[] args) {
		
		double a, b,  factc = 0, c, resultado = 0;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Dime los dos números y te diré el valor de su combinatorio");
		a = sc.nextInt();
		b = sc.nextInt();
		
		if ((a<b) || (a<0) || (b < 0)) {
			System.out.println("Datos incorrectos");
		}
		c = a-b;
		
		resultado =  (factorial(a) / (factorial(b) * factorial(c)));
		System.out.println("El combinatorio de estos dos números es: " + resultado);
	}
	
	/**
	 * Metodo que calcula el fctoruial de un número n, recibido como parámetro
	 * @param num
	 * @return
	 */
	public static double factorial(double num) {
		for (int i = (int) (num-1); i > 0; i--) {
			num = num * i;
		}
		return num;
	}
	
}


