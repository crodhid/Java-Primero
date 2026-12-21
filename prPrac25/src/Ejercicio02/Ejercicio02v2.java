package Ejercicio02;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

public class Ejercicio02v2 {


	public static void main(String[] args) {
		BufferedInputStream entrada = null;


		try (InputStream bis = Files.newInputStream(Path.of("./src/Ejercicio01/datos1.txt"))){

			byte [] arrayDatos = bis.readAllBytes();
			System.out.println("Datos leidos: " + Arrays.toString(arrayDatos));



		} catch (Exception e) {
			// TODO: handle exception
		}



	}
}
