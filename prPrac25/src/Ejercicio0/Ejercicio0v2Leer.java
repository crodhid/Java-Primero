package Ejercicio0;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

public class Ejercicio0v2Leer {

public static void main(String[] args) {
		
		String cadena = "";
		int caracter = 0;
		try (BufferedReader lectura = new  BufferedReader(new FileReader(new File("./src/Ejercicio0/Prueba.txt")))){

			cadena = lectura.readLine();
			while (cadena != null) {
				System.out.println(cadena);
				cadena = lectura.readLine();
			}
			
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		
	}
}
