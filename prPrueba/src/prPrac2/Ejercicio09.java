package prPrac2;

import java.util.Scanner;

public class Ejercicio09 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		boolean estado = false;
		int codigo, provincia, tipOperacion, numOperacion, proceso1000;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Dime el código y te lo daré descodificado");
		
		codigo = sc.nextInt();
		
		while (estado != true) {
			if ((codigo > 9999) || (codigo < 1000))  {
			System.out.println("ERROR: CÓDIGO INVALIDO, INTRODUCE EL VALOR DE NUEVO");
			
			codigo = sc.nextInt();			
		}else {
			estado = true;
		}
		}
		
		provincia = codigo / 1000;
		
		//La variable proceso es para poder guardar el resto de una division para poder sacar el valor de tipOperacion
		proceso1000 = codigo %1000;
		
		tipOperacion = proceso1000 /100;
		
		numOperacion = proceso1000 % 100;
		
		System.out.println("\tPROVINCIA: " + provincia
				+ "\n\t TIPO DE OPERACIÓN: " + tipOperacion
				+ " \n\t NÚMERO DE OPERACIÓN: " +numOperacion);
		
	}

}
