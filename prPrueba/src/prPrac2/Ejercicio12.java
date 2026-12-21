package prPrac2;

import java.util.Scanner;

public class Ejercicio12 {

	public static void main(String[] args) {

		char operacion;
		double num1, num2;
		boolean estado = false;
		String resultado = "El resultado de tu operación es: ";
		char pregunta = 's';
		
		do {
			Scanner sc = new Scanner(System.in);

			System.out.println("Dime el carácter de la operación: + / * -  ");

			operacion = sc.next().charAt(0);

			do {

				if ((operacion == '+') || (operacion == '*') || (operacion == '-') || (operacion == '/')) {
					estado = true;
				}else {
					System.out.println("Carácter introducido incorrecto, introduzcalo de nuevo");
					operacion = sc.next().charAt(0);
				}

			} while (estado != true);


			System.out.println("Introduce los números a los que quieras hacerle la operación respectivamente");
			num1 = sc.nextDouble();
			num2 = sc.nextDouble();

		

		switch (operacion) {
		case '+':
			System.out.println(resultado + (num1 + num2));
			break;
		case '-':
			System.out.println(resultado +  (num1 - num2));
			break;
		case '*':
			System.out.println(resultado + (num1*num2));
			break;
		case '/':
			if (num2 == 0) {
				System.out.println("Error division por cero.");
			}else {
				System.out.println(resultado + (num1 / num2));}

		default: 
			break;
		}

		
		/*Limpio el buffer*/
		sc.nextLine();
	System.out.println("Desea realizar otra operación? (s/n)");
	pregunta = sc.next().charAt(0);


		} while (Character.toUpperCase(pregunta) == 'S');
		System.out.println("Programa finalizadoz");
	}}