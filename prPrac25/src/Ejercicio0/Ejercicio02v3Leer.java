package Ejercicio0;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

public class Ejercicio02v3Leer {

	public static void main(String[] args) {
		
		
		int caracter = 0;
		try (BufferedReader lectura = new  BufferedReader(new FileReader(new File("./src/Ejercicio0/Prueba.txt")))){

		String cadena = lectura.readAllAsString();
		System.out.println(cadena);
			
			
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
	
}
