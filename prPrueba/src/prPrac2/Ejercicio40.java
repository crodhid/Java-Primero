package prPrac2;

import java.util.Scanner;

public class Ejercicio40 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		double numero, resultado, cont500 = 0, cont200 = 0, cont100 = 0, cont50 = 0, cont20 = 0, cont10 = 0, cont5 = 0, 
		cont2 = 0, cont1 = 0, cont05 = 0,cont02 = 0,cont01 = 0,cont005 = 0,cont002 = 0,cont001 = 0;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Dime el número y te lo desgloso en billetes");
		numero = sc.nextDouble();
		
		if ((int) numero / 500 != 0) {
			cont500 = (int) numero / 500;
			numero = numero % 500;
			System.out.println(cont500 + " billetes de 500");
		}if ((int)numero / 200 != 0) {
			cont200 = (int) numero / 200;
			numero = numero % 200;
			System.out.println(cont200 + " billetes de 200");
		}if ((int) numero / 100 != 0) {
			cont100 = (int)numero /100;
			numero = numero % 100;
			System.out.println(cont100 + " billetes de 100");
		}if ((int)numero / 50 != 0) {
			cont50 = (int)numero / 50;
			numero = numero % 50;
			System.out.println(cont50 + " billetes de 50");
		}if ((int)numero / 20 != 0) {
			cont20 = (int)numero / 20;
			numero = numero % 20;
			System.out.println(cont20 + " billetes de 20");
		}if ((int)numero / 10 != 0) {
			cont10 = (int)numero / 10;
			numero = numero % 10;
			System.out.println(cont10 + " billetes de 10");
		}if ((int)numero / 5 != 0) {
			cont5 = (int)numero / 5;
			numero = numero % 5;
			System.out.println(cont5 + " billetes de 5");
		}if ((int)numero / 2 != 0) {
			cont2 = (int)numero / 2;
			numero = numero % 2;
			System.out.println(cont2 + "monedas de 2 euros");
		}if ((int)numero / 1 != 0) {
			cont1 = (int)numero / 1;
			numero = numero % 1;
			System.out.println(cont1 + " monedas de 1 euro");
		}if (numero / 0.5 != 0) {
			cont05 = (int) (numero / 0.5);
			numero = (int) (numero % 0.5);
			System.out.println(cont05 + " monedas de 50 centimos");
		}if (numero / 0.2 != 0) {
			cont02 = (int) (numero / 0.2);
			numero = (int) (numero % 0.2);
			System.out.println(cont02 + " monedas de 20 centimos");
		}if (numero / 0.1 != 0) {
			cont01 = (int) (numero / 0.1);
			numero = (int) (numero % 0.1);
			System.out.println(cont01 + " monedas de 10 centimos");
		}if (numero / 0.05 != 0) {
			cont005 = (int) (numero / 0.05);
			numero = (int) (numero % 0.05);
			System.out.println(cont005 + " monedas de 5 centimos");
		}if (numero / 0.02 != 0) {
			cont002 = (int) (numero / 0.02);
			numero = (int) (numero % 0.02);
			System.out.println(cont002 + " monedas de 2 centimos");
		}if (numero / 0.01 != 0) {
			cont001 = (int) (numero / 0.01);
			System.out.println(cont001 + " monedas de 1 centimo");
		}
	}

}
