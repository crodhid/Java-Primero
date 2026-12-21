package ejercicio6;

import java.io.*;

public class Ejercicio6v2 {

	public static void main(String[] args) {
		
		
		
		try(FileReader fr = new FileReader(new File("./src/ejercicio6/Ejercicio6v2.java"))){
			
			System.out.print(fr.readAllAsString());
		}
		catch(FileNotFoundException e) {
			System.out.println("Fichero no encontrado");
		}
		catch(IOException e) {
			System.out.println("Error de E/S");
		}
		
	}

}
