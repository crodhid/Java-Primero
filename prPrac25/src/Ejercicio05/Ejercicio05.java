package Ejercicio05;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class Ejercicio05 {

	public static void main(String[] args) {

		final int tamBuffer = 16*1024;

		Scanner sc = new Scanner(System.in);
		BufferedInputStream lectura = null;
		BufferedOutputStream escribir = null ;
		File archivoOriginal = solicitudNombre();
		try {
			

			lectura = new BufferedInputStream(new FileInputStream(archivoOriginal));
			escribir = new BufferedOutputStream(new FileOutputStream(new File("./src/Ejercicio05/copia" 
					+ archivoOriginal.getName())));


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

	public static File solicitudNombre() {


		String nomArchivo;

		try (Scanner sc = new Scanner(System.in)){

			System.out.println("Nombre del archivo a copiar");
			nomArchivo = sc.nextLine();
		}

		File archiFile = new File(nomArchivo);
		if (!archiFile.exists()) {
			System.out.println("Archivo no encontrado");
			System.exit(0);

		}
		return archiFile;

	}


}

