package ejercicio6;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class Ejercicio6v4 {

	public static void main(String[] args) {
		
		List<String> miListaString = null;
		
		Path miPath= Paths.get("./src/ejercicio6/Ejercicio6v4.java");
		
		Charset charset = Charset.forName("ISO-8859-1");
		
		try {
			miListaString = Files.readAllLines(miPath,charset);
			
		}
		
		catch(FileNotFoundException e) {
			System.out.println("Fichero no encontrado");
		}
		catch(IOException e) {
			System.out.println("Error de E/S");
		}
		
		for(String linea : miListaString) {
			System.out.println(linea);
		}
		
		
		
		
		try {
			List<String> miListaString2 = Files.readAllLines(Path.of("./src/ejercicio6/Ejercicio6v4.java"));
			for(String linea : miListaString2) {
				System.out.println(linea);
			}
			
		}
		catch(IOException e) {
			System.out.println("Error de E/S");
		}
	}

}
