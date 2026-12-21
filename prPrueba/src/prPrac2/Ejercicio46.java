package prPrac2;

import java.util.Scanner;

public class Ejercicio46 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		char caracter = ' ';
		boolean estado = true;
		int num;
		
		Scanner sc = new Scanner(System.in);
		
		do {
			num = (int) (Math.random()*2+1);
			if (num == 1) {
				System.out.println("Ha salido --> Cara");
			}else {
				System.out.println("Ha salido--> Cruz");
			}
			System.out.println("Desea volver a lanzar la moneda	(s/n)");
			caracter = sc.next().charAt(0);
			if (caracter == 's') {
				estado = true;
			}else {
				estado = false;
			}
		} while (estado != false);
		
		
	}

}
