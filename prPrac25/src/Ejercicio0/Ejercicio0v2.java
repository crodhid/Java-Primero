package Ejercicio0;

import java.io.*;

public class Ejercicio0v2 {

	public static void main(String[] args) {

		//try con recursos
		//el true lo que hace es que no machaca el archivo si no que escribe a continuacion
		try (BufferedWriter flujo = new BufferedWriter(
				new FileWriter(
						new File("./src/Ejercicio0/Prueba,txt"),true)); ){

			flujo.write("Primera linea dentro del archivo");
			flujo.newLine();
			//lo reconoce como una tabulacion al no estar dentro de una cadena 
			//como su numerico ascii
			flujo.write(9);
			flujo.write("x");
			flujo.newLine();



		}catch (FileNotFoundException e3) {
			System.out.println("No se ha encontrado el archivo");
		} catch (IOException e) {
			System.out.println("Exception io");

		}




	}

}
