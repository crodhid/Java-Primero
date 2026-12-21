package Ejercicio0;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

public class Ejercicio0Leer {

	public static void main(String[] args) {
		
		String cadena = "";
		int caracter = 0;
		try (BufferedReader lectura = new  BufferedReader(new FileReader(new File("./src/Ejercicio0/Prueba.txt")))){

			caracter = lectura.read();
			while (caracter != -1) {
				System.out.print((char) caracter);
				caracter = lectura.read();
			}
			
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		
	}
	
}
