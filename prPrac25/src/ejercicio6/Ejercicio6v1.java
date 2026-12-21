package ejercicio6;

import java.io.*;
import java.nio.charset.Charset;

public class Ejercicio6v1 {

	public static void main(String[] args) {
		
		BufferedReader entrada = null;
		
		try {
			entrada = new BufferedReader(
					new FileReader(
							new File("./src/ejercicio6/Ejercicio6v1.java"),
							Charset.forName("UTF-8")));
			
			String lineaLeida;
			lineaLeida = entrada.readLine();
			while(lineaLeida!=null) {
				
				System.out.println(lineaLeida);
				lineaLeida = entrada.readLine();
			}
		}
		catch(FileNotFoundException e) {
			System.out.println("No se ha encontrado el fichero");
		}
		catch(IOException e) {
			System.out.println("Error de E/S");
		}
		
		finally {
			try {
				if (entrada!=null) entrada.close();
			}
			catch (IOException e1) {
				//e1.printStackTrace();
				System.out.println("No se ha podido cerrar el archivo");
			}
			catch(NullPointerException e) {
				System.out.println("No se ha podido cerrar el archivo");
			}
		}
		
	}

}
