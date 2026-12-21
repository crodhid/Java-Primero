package prPrac2;

import java.util.Scanner;

public class Ejercicio53 {

	public static void main(String[] args) {
		
		char letra;
		char letra1, letra2, letra3;
		int contador = 0;
		boolean resultado = false;
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Teclee un carácter: ");
		letra = sc.next().charAt(0);
		
		while (letra != '.') {
			if (letra == 'a' && contador == 0) {
				contador++;
			}else if (letra == 'b' && contador == 1) {
			contador++;	
			}else if (letra == 'c' && contador == 2) {
				resultado = true;
			}else {
				contador = 0;
			}
			System.out.print("Teclee un carácter: ");
			letra = sc.next().charAt(0);
		}
		if (resultado == true) {
			System.out.println("Se ha encontrado la cadena abc");
		}else {
			System.out.println("No se ha encontrado la cadena abc");
		}
		
		
	}
}
