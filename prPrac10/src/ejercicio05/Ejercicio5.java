package ejercicio05;

import java.util.*;

public class Ejercicio5 {

	public static void main(String[] args) {
		
		//------------------------------------------------------------
		//Creacion de varios mapas HashMap y LinkedHashMap
		//------------------------------------------------------------
		Map<String, String> dic = new HashMap<String, String>();
		
		dic.put("hola", "hello");
		dic.put("coche", "car");
		dic.put("boligrafo", "pen");
		dic.put("pantalla", "screen");
		dic.put("casa", "house");
		dic.put("LIBRO", "BOOK");
		dic.put("copa", "cup");
		
		
		System.out.println(dic);
		
		
		
		Map<String, String> dic2 = new LinkedHashMap<String, String>();
		
		dic2.put("hola", "hello");
		dic2.put("coche", "car");
		dic2.put("boligrafo", "pen");
		dic2.put("pantalla", "screen");
		dic2.put("casa", "house");
		dic2.put("LIBRO", "BOOK");
		dic2.put("copa", "cup");
		
		
		System.out.println(dic2);
		
		System.out.println("Traduccion de casa: "+dic.get("casa"));
		System.out.println("Traduccion de libro: "+dic2.get("LIBRO"));
		
		
		//Crea un mapa a partir de otro ya creado, por ejemplo un TreeSet, a partir de un HashMap, o bien con la 
		//ayuda del método putAll. 
		
		SortedMap<String,String> dic3 = new TreeMap<>(dic);  //Creamos la coleccion a traves del constructor
		
		
		System.out.println(dic3);
		
		
		//Crear un mapa ordenado y rellenarlo con putAll
		SortedMap<String,String> dic4 = new TreeMap<>();
		
		dic4.putAll(dic);
		dic4.put("mesa", "table");
		dic4.put("naranja", "orange");
		dic4.put("azul", "blue");
		dic4.put("ordenador", "computer");
		//Si añadimos un elemento repetido nos devuelve el value anterior, 
		//y modifica el value con el nuevo valor
		if(dic4.put("ordenador", "computer").equals("ordenador"))//Elemento repetido
			System.out.println("Clave repetida");
		else
			System.out.println("Elemento añadido");
		
		System.out.println(dic4);
		
		
		
		//Prueba a crear un diccionario donde las claves estén ordenadas de forma inversa, prueba con clases 
		//anónimas y con expresiones lambda. 
		
		//Para ello creamos el mapa ordenado TreeMap, y añadirle todas las entradas de 
		//otro mapa ya creado con putAll, pero especificando nosotros nuestro
		//propio criterio de ordenacion (interfaz Comparator)
		
		
		//Version 1: Con una CLASE EXTERNA que implementa la interfaz Comparator
		
		SortedMap<String, String> dic5 = new TreeMap<String, String>(new Comparador());
		dic5.putAll(dic4);
		
		System.out.println("Diccionario 5 ordenado de forma descendente: "+dic5);
		
		
		
		//Version 2: Con una CLASE ANONIMA que implementa la interfaz Comparator
		SortedMap<String, String> dic6 = new TreeMap<String, String>(
				new Comparator<String>() {

				@Override
				public int compare(String o1, String o2) {
					
					return o2.compareTo(o1);
				}//End compare
			}//End Comparator
		);
		dic6.putAll(dic4);
		System.out.println("Diccionario 6 ordenado con una clase anonima: "+dic6);
		
		
		//Version 3: Con una CLASE ANONIMA con expresiones lambda
		SortedMap<String, String> dic7 = new TreeMap<String, String>(
					(String o1, String o2) -> {return o2.compareTo(o1);}
				);
		dic7.putAll(dic4);
		
		System.out.println("Diccionario 7 ordenado con una expresion lambda: "+dic7);
		
		
		
		//Version 4: Con una expresion lambda reducida
		SortedMap<String, String> dic8 = new TreeMap<String, String>((o1, o2) -> o2.compareTo(o1));
		dic8.putAll(dic4);
	
		System.out.println("Diccionario 8 ordenado con una expresion lambda: "+dic8);
		
	}

}
