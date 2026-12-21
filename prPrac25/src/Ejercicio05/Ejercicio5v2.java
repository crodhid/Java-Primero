package Ejercicio05;

import java.io.*;
import java.nio.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Scanner;

public class Ejercicio5v2 {

	public static void main(String[] args) {

		final int tamBuffer = 16*1024;

		InputStream lectura = null;
		OutputStream escribir = null ;
		Path archivoOriginal = solicitudNombre();
		Path archivoCopia = Path.of("./src/Ejercicio05/Copia" + archivoOriginal.getFileName().toString());
		try {
			

			lectura = Files.newInputStream(archivoOriginal, StandardOpenOption.READ);
			escribir = Files.newOutputStream(archivoCopia, StandardOpenOption.CREATE, StandardOpenOption.APPEND);


			int cantidadBytes = 0;
			byte [] buffer = new byte[tamBuffer];
			
			while ((cantidadBytes = lectura.read(buffer, 0, tamBuffer)) != -1) {
				escribir.write(buffer,0, cantidadBytes);
				System.out.println("--");
			}
			
				

		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}catch (IOException e) {
			e.printStackTrace();
		}finally {
			try {
				if (lectura != null) {
					lectura.close();
				}
				
				if (escribir != null) {
					escribir.close();;
				}
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}





	}

	public static Path solicitudNombre() {


		String nomArchivo;

		try (Scanner sc = new Scanner(System.in)){

			System.out.println("Nombre del archivo a copiar");
			nomArchivo = sc.nextLine();
		}

		Path archiFile = Path.of(nomArchivo);
		if (!Files.exists(archiFile)) {
			System.out.println("Archivo no encontrado");
			System.exit(0);

		}
		return archiFile;

	}


}

