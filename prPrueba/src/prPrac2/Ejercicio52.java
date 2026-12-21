package prPrac2;

import java.util.Scanner;

public class Ejercicio52 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int numTiradas, contador = 0, num1, num2, contadorCarasTotal = 0, caras = 0, 
				cruces = 0, contadorConsec = 0;
		boolean estado = true;
		Scanner sc = new Scanner(System.in);

		System.out.println("Cúantas tiradas vas a realizar");
		numTiradas = sc.nextInt();

		while (contador < numTiradas) {
			num1 = (int) (Math.random()*2);
			num2 = (int) (Math.random()*2);

			if (num1== 0 && num2 == 0) {
				contadorConsec ++;;
				estado = true;
				caras += 2;
			}else if (num1==1 && num2 == 1) {
				cruces += 2;
				estado = false;
			}else if (num1== 0 && num2 == 1) {
				cruces++;
				caras++;
				estado = false;
			}else if (num1 == 1 && num2 == 0) {
				cruces++;
				caras++;
				estado = false;
			}
			
			contador++;
			
			if (estado == false) {
				if (contadorConsec > contadorCarasTotal) {
					contadorCarasTotal = contadorConsec;
					contadorConsec = 0;
				}else {
					contadorConsec = 0;
				}
			}
			
			System.out.println(num1 + " " + num2);
			
			


		}
		System.out.println(caras + " " + cruces + " " + contadorCarasTotal);
	}
}
