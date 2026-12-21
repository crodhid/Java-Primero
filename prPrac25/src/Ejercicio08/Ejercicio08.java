package Ejercicio08;

import java.io.BufferedInputStream;
import java.nio.file.Path;
import java.util.Scanner;

public class Ejercicio08 {

	public static void main(String[] args) {
		
		Path ruta = Path.of("./src/Ejercicio08/documento.txt");
		System.out.println(cuentaPalabrasFichero(ruta));
		
	}
	
	
	public static int cuentaPalabrasFichero(Path ruta) {
		int cont = 0;
		try (Scanner sc = new Scanner(ruta)){
			
			while (sc.hasNext()) {
				sc.next();
				cont++;
			}
			
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		return cont;
	}
	
}
