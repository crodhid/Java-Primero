package Ejercicio12;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Iterator;

public class Ejercicio12 {

	public static void main(String[] args) {
		
		String [] nombre = {"Cristian", "Rubén"};
		String  [] apellido = {"Rodríguez", "Rodríguez"};
		String [] telefono = {"12334566", "121212121"};
		
		File archivo = new File("./src/Ejercicio12/objetos.txt");
		
		try (ObjectOutputStream entradaObjeto = new ObjectOutputStream(new FileOutputStream(archivo))){
			
			for (int i = 0; i < nombre.length; i++) {
				entradaObjeto.writeObject(new Persona(nombre[i], apellido[i], telefono[i]));
			}
			
			
			
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		
		//recuperacion de objetos
		try (ObjectInputStream lecturaObjeto = new ObjectInputStream(new FileInputStream(archivo))){
			
			Persona [] personas = new Persona[2];
			
			for (int i = 0; i < personas.length; i++) {
				Persona pers = (Persona) lecturaObjeto.readObject();
				personas[i] = pers;
				System.out.println(pers);
			}
			
			
			
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		
	}
	
}
