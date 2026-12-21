package prPrac1;

import java.util.Scanner;

public class Ejercicio16 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int u, v, temporal;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Dime los dos números en el orden que quieras y "
				+ "al final te los mostraré cambiados");
		u = sc.nextInt();
		v = sc.nextInt();
		
		temporal = u;
		u = v;
		v = temporal;
		
		System.out.println("Los números con orden distinto es: " + u + " , "+v);
		
	}

}
