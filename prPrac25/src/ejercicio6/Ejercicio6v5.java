package ejercicio6;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Ejercicio6v5 {

	public static void main(String[] args) {
		
		String lineaLeida ="";
		
		try(BufferedReader br = Files.newBufferedReader(
				Paths.get("./src/ejercicio6/Ejercicio6v5.java"),Charset.forName("ISO-8859-1"))){
			while ((lineaLeida = br.readLine())!=null) {
				System.out.println(lineaLeida);
			}
		}
		catch(java.nio.file.NoSuchFileException e) {
			System.out.println("Fichero no encontrado");
		}
		catch(IOException e) {
			System.out.println("Error de E/S");
		}
		
	}

}
