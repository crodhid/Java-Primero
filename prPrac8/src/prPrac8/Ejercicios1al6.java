package prPrac8;

import java.util.Scanner;

public class Ejercicios1al6 {


	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		//		/*Ejercicio 01*/
		//
		//		int [] Ejercicio1 = new int [10];
		//		int suma = 0;
		//
		//		/*LLenar el array*/
		//		for (int i = 0; i < Ejercicio1.length; i++) {
		//			System.out.println("Dime un número");
		//			Ejercicio1[i] = sc.nextInt();
		//		}
		//
		//		/*Visualizar y sumar los pares*/
		//
		//		for (int i = 0; i < Ejercicio1.length; i++) {
		//			if (i %2 == 0) {
		//				System.out.println(Ejercicio1[i] + " ");
		//				suma += Ejercicio1[i];
		//			}
		//		}
		//
		//		System.out.println("La suma es: " + suma);

		//		/*Ejercicio 02*/
		//
		//		System.out.println("\nEjercicio 2 -------------------");
		//		int [] ejercicio2 = new int [12];
		//
		//
		//
		//		ejercicio2[1] = 39;
		//		ejercicio2[2] = -2;
		//		ejercicio2[4] = 0;
		//		ejercicio2[6] = 14;
		//		ejercicio2[8] = 5;
		//		ejercicio2[9] = 120;
		//
		//		for (int i = 0; i < ejercicio2.length; i++) {
		//			System.out.println(ejercicio2 [i]);
		//		}




		//		/*Ejercicio 4 Muestra el array a la inversa*/
		//
		//		System.out.println("\nEjercicio 4 ------------------");
		//		
		//		int [] 	ejercicio4 = new int [8];
		//		for (int i = 0; i < ejercicio4.length; i++) {
		//			System.out.println("Introduce un número");
		//			ejercicio4[i] = sc.nextInt();
		//		}
		//		
		//		//Se empieza en length - 1 pq te pilla que hay 8 elementos pero tus posiciones van del 0 al 7
		//		for (int j = ejercicio4.length - 1; j >= 0; j--) {
		//			System.out.println(ejercicio4[j]);
		//		}


		/*Ejercicio 5*/

		System.out.println("\nEjercicio 5 ------------------");
		int  [] ejercicio5 = new int[20];

		int contador = 0 , suma = 0;

		for (int i = 0; i < ejercicio5.length; i++) {
			ejercicio5[i] = (int) (Math.random() *100+1);
		}

		for (int i = 0; i < ejercicio5.length; i++) {
			System.out.println(ejercicio5[i] + " su posición en el array es: " + i);
			if (i % 2 != 0 && ejercicio5[i]%2==0) {
				suma += ejercicio5[i];
				contador++;
			}
		}
		System.out.println("La suma es de: " + suma + " y ha habido: " + contador + " sumas");



		/*Ejercicio 6*/
		System.out.println("\nEjercicio 6 ------------------");
		System.out.println("Dime cuantos alumnos han realizado el examen");
		double [] notas = new double [(int) sc.nextDouble()];
		double alta = Double.MIN_VALUE, baja = Double.MAX_VALUE , media = 0;

		/*Relleno el array*/
		for (int i = 0; i < notas.length; i++) {
			System.out.println("Introduce la nota del alumno " + (i+1));
			notas[i] = sc.nextDouble();
		}

		/*Compruebo ahora visualizandolo*/
		for (int i = 0; i < notas.length; i++) {
			if (notas[i] > alta) {
				alta = notas[i];
			}

			if (notas[i] < baja) {
				baja = notas[i];
			}
			media += notas[i];
		}

		System.out.println("La nota mas alta es: " + alta + 
				" la nota más baja es: " + baja + 
				" y la media es: " + media / notas.length);

	}


}
