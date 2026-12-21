package prPrac2;

import java.util.Scanner;

public class Ejercicio05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int puestos;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Dime los puestos que has obtenido");
		puestos = sc.nextInt();
		
		if (puestos < 60) {
			System.out.println("Grado E");
		}else if ((puestos >=60) && (puestos<70) ) {
			System.out.println("Grado D");
		}else if ((puestos >= 70) && (puestos < 80)) {
			System.out.println("Grado C");
		}else if ((puestos >= 80) && (puestos <90)) {
			System.out.println("Grado B");
		}else {
			System.out.println("Grado A");
		}
		
	}

}
