package Ejercicio10;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ejercicio10 {

	public static void main(String[] args) {
		
		/**
		 * En este programa estoy leyendo un archivo con la clase scanner, guardandolos dentro de una lista
		 * para posteriormente ordenarlos con una clase externa
		 * 
		 * tengo que dividir la lectura y la escritura porque cuando se crea el bufferedwriter directamente
		 * se borra el archivo
		 */
		
		File archivo = new File("./src/Ejercicio10/datos1.txt");

		List<Integer> listaNumeros = new ArrayList<>();

		// 1. Leer
		try (Scanner sc = new Scanner(archivo)) {
		    while (sc.hasNextInt()) {
		        listaNumeros.add(sc.nextInt());
		    }
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		System.out.println(listaNumeros);
		listaNumeros.sort(new ordenaNumeros());
		System.out.println(listaNumeros);

		// 2. Escribir
		try (BufferedWriter escribir = new BufferedWriter(new FileWriter(archivo))) {
		    for (Integer n : listaNumeros) {
		        escribir.write(n.toString());
		        escribir.newLine();
		    }
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		
		
	}
	
}
