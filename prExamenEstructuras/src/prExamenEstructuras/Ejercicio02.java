package prExamenEstructuras;

import java.util.Scanner;

public class Ejercicio02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int atletas, cont = 0 , maxAtleta = 0;
		double num1 = 0, num2 = 0, num3 = 0 ,maxTiro = 0;
		Scanner sc = new Scanner(System.in);
		
		System.out.print("¿Cuántos atletas participarán en la prueba? ");
		atletas = sc.nextInt();
		
		while (atletas > cont) {
			cont++;
			num1 = Math.random()*30+50;
			num2 = Math.random()*30+50;
			num3 = Math.random()*30+50;
			if (num1 > maxTiro) {
				maxTiro = num1;
				maxAtleta = cont;
			}
			if (num2 > maxTiro) {
				maxTiro = num2;
				maxAtleta = cont;
			}
			if (num3 > maxTiro) {
				maxTiro = num3;
				maxAtleta = cont;
			}
			System.out.println("Lanzamientos del atleta : " + cont + ": " + num1 + " " + num2 +
					" "+ num3 );
			
		}
		System.out.println("Mejor lanzamiento: " + maxTiro + " metros, realizado por el atleta " + maxAtleta);
	}

}
