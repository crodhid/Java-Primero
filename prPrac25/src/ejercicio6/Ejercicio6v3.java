package ejercicio6;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Scanner;

public class Ejercicio6v3 {

	public static void main(String[] args) {
		
		Scanner sc = null;
		
		try {
			sc = new Scanner(new File("./src/ejercicio6/Ejercicio6v3.java"));
			String linea;
			while(sc.hasNextLine()) {
				linea = sc.nextLine();
				
				System.out.println(linea);
			}
		}
		
		catch(FileNotFoundException e) {
			System.out.println("Fichero no encontrado");
		}
		
		
		
		try(Scanner sc1 = new Scanner(Path.of("./src/ejercicio6/Ejercicio6v3.java"))){
			String linea;
			while(sc1.hasNextLine()) {
				linea = sc1.nextLine();
				System.out.println(linea);
			}
			
		}
		catch(FileNotFoundException e) {
			System.out.println("Fichero no encontrado");
		}
		catch(IOException e1) {
			e1.printStackTrace();
		}
		
	}

}
