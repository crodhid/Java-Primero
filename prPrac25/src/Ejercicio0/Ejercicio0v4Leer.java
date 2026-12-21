package Ejercicio0;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.List;

public class Ejercicio0v4Leer {

	public static void main(String[] args) {


		int caracter = 0;
		try (BufferedReader lectura = new  BufferedReader(new FileReader(new File("./src/Ejercicio0/Prueba.txt")))){

			List<String> lineas = lectura.readAllLines();
			
			for (String string : lineas) {
				System.out.println(string);
			}
			


		} catch (Exception e) {
			// TODO: handle exception
		}
	}
}
