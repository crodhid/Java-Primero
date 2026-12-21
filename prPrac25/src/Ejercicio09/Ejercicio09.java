package Ejercicio09;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Ejercicio09 {

	public static void main(String[] args) {
		
		
		/**
		 * Programa que:
		 * 1. crea un mapa y le mete clave y valores que quiero sustituir en un archivo
		 * 2. creo una cadena y le meto todo el contenido del fichero
		 * 3. dentro de un foreach guardo en la cadena el sustituto que yo le he especificado en el mapa
		 */
		
		Map<String, String> miMapaCensura = new TreeMap<>();
		
		miMapaCensura.put("acordarme", "recordar");
		miMapaCensura.put("hidalgo", "noble");
		File archivo = new File("./src/Ejercicio09/datos1.txt");
		File archivoNuevo = new File("./src/Ejercicio09/copiadatos.txt");
		try (BufferedReader lectura = new BufferedReader(new FileReader(archivo));
				BufferedWriter escribir = new BufferedWriter(new FileWriter(archivoNuevo)))
		{
			
			String cadena = lectura.readAllAsString();
			
			for (String s : miMapaCensura.keySet()) {
				cadena = cadena.replaceAll(s, miMapaCensura.get(s));
			}
			
			escribir.write(cadena);
			
			
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		
	}
	
	
}
