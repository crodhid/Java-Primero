package Ejercicio03;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.nio.charset.Charset;

public class Ejercicio03 {

	public static void main(String[] args) {

		String s = "En un lugar de la Mancha de cuyo nombre no quiero acordarme, " +
				"no ha mucho tiempo que vivía un hidalgo de los de lanza en " +
				"astillero, adarga antigua, rocín flaco y galgo corredor...";

		int cont = 0;
		//Se le pone el charset.defaultcharset que te lo pone para poder poner acentos y eso
		try (BufferedWriter escribir = new BufferedWriter(new FileWriter
				(new File("./src/Ejercicio03/introquijote.txt"), Charset.defaultCharset()))){

			while (cont != s.length()-1) {
				escribir.write(s.charAt(cont));
				cont++;
			}

		} catch (Exception e) {
			// TODO: handle exceptiona
		}

	}

}
