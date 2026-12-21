package Ejercicio04;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.List;

public class Ejercicio04 {

	public static void main(String[] args) {
		
		try (BufferedWriter escribir = new BufferedWriter(new FileWriter(new File("./src/Ejercicio04/Prueba.txt")))){
			
			//abro un objeto de bufferedreader para leer mi txt con las filas para tener una lista
			BufferedReader lectura = new BufferedReader(new FileReader(new File("./src/Ejercicio04/introquijote.txt")));
			List<String> lista = lectura.readAllLines();
			
			for (String cont : lista) {
				escribir.write(cont);
				//le meto un salto de linea cada vez que acabe una linea
				escribir.newLine();
			}
			
			
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		
	}
	
}
