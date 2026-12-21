package ejercicio7;

import java.io.*;
import java.nio.charset.Charset;
import java.util.Scanner;

public class Ejercicio7v1 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in); 

		// Pedir al usuario el nombre del archivo que queremos encriptar 
		System.out.print("Nombre del archivo a encriptar: "); 
		String nombreFile = sc.nextLine(); 
		// Por ejemplo: "./src/ejercicio7/FicheroEncriptado.java", "c:/datos.txt", ... 

		// Crear el fichero encriptado 
		crearFicheroEncriptado(nombreFile);  

		System.out.println("El fichero encriptado ha sido creado"); 

		System.out.println("Pulse una tecla para visualizar el archivo creado..."); 
		sc.nextLine(); 

		mostrarFicheroEncriptado(nombreFile); 

		sc.close();
		
	}

	
	private static void crearFicheroEncriptado (String nomFile) {
		File ficheroE = new File(nomFile);
		
		File ficheroS = new File(nomFile+".ecr");
		
		BufferedReader entrada = null;
		PrintWriter salida = null;
		
		try {
			entrada = new BufferedReader(
					new FileReader(ficheroE,Charset.forName("ISO-8859-1")));
			
			salida = new PrintWriter(
						new BufferedWriter(
							new FileWriter(ficheroS,Charset.forName("ISO-8859-1"))));
			
			
			String linea;
			linea = entrada.readLine();
			while(linea!=null) {
				salida.println(UtilCarCad.encriptaCadena(linea));
				linea = entrada.readLine();
			}
			
			
		}
		catch(FileNotFoundException e) {
			System.out.println("Fichero no encotrado");
		}
		catch(IOException e) {
			System.out.println("Error de E/S");
		}
		
		finally {
			try {
				entrada.close();
				salida.close();
			}
			catch(FileNotFoundException e) {
				System.out.println("Fichero no encontrado");
			}
			catch(NullPointerException e1) {
				System.out.println("Puntero nulo");
			}
			catch(IOException e) {
				System.out.println("Error de E/S");
			}
		}
	}
	
	private static void mostrarFicheroEncriptado (String nomFile) {
		File ficheroE = new File(nomFile+".ecr");
		
		BufferedReader br = null;
			
		try{
			br = new BufferedReader(
					new FileReader(ficheroE,Charset.forName("ISO-8859-1")));
			
			String linea;
			linea = br.readLine();
			while(linea!=null) {
				System.out.println(UtilCarCad.desencriptaCadena(linea));
				linea = br.readLine();
			}
			
		}
		catch(FileNotFoundException e) {
			System.out.println("Fichero no encontrado");
		}
		catch(IOException e) {
			System.out.println("Error E/S");
		}
	}
	
}
