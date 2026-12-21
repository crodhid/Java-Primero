package Ejercicio01;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;

public class Ejercicio1v2 {

	public static void main(String[] args) {

		byte [] arrayByte = new byte [1024*32];

		Arrays.fill(arrayByte, (byte)1);

		//Con un try con recursos te ahorras el tener que poner el bloque finally
		try (BufferedOutputStream bufferEscritura = new BufferedOutputStream(
				new FileOutputStream(
						new File(("./src/Ejercicio01/datos1.txt"))));){

			bufferEscritura.write(arrayByte);
			System.out.println("El fichero se ha creado correctamente");

		} catch (FileNotFoundException e) {
			System.out.println("No se ha podido encontrar el archivo");
		}catch (IOException e) {
			System.out.println("Problema al escribir el archivo");
		}
		}



	}

