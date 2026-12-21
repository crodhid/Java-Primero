package Ejercicio03;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;

public class Ejercicio3v2 {

	public static void main(String[] args) {

		String s = "En un lugar de la Mancha de cuyo nombre no quiero acordarme, " +
				"no ha mucho tiempo que vivía un hidalgo de los de lanza en " +
				"astillero, adarga antigua, rocín flaco y galgo corredor...";

		int cont = 0;

		try (BufferedWriter escribir = new BufferedWriter(new FileWriter(new File("./src/Ejercicio03/introquijote.txt")))){

			

		} catch (Exception e) {
			// TODO: handle exception
		}

	}

}
