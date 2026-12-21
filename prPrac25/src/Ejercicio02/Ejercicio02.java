package Ejercicio02;

import java.io.BufferedInputStream;
import java.io.FileInputStream;

public class Ejercicio02 {

	public static void main(String[] args) {
		BufferedInputStream entrada = null;
		
		
		
		try {
			
			entrada = new BufferedInputStream(new FileInputStream("./src/Ejercicio01/datos1.txt"));
			
			
			byte [] arrayDatos = entrada.readAllBytes();
			
			for (int i = 0; i < arrayDatos.length; i++) {
				System.out.print(arrayDatos[i]);
			}
			
			
			
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
	
}
