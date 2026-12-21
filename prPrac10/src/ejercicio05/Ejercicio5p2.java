package ejercicio05;

import java.util.*;
import java.util.Map.Entry;

public class Ejercicio5p2 {

	public static void main(String[] args) {
		
		Map<String, String> dic = new HashMap<String, String>();
		
		dic.put("coche", "car");
		dic.put("boligrafo", "pen");
		dic.put("pantalla", "screen");
		dic.put("casa", "house");
		dic.put("LIBRO", "BOOK");
		dic.put("copa", "cup");
		
		
		//Obtén las claves de alguno de los diccionarios que has creado, y almacénalas en un Set. 
		Set<String> claves = dic.keySet();
		
		System.out.println(claves);
		
		//Recorrer el mapa por claves
		for(String elem: claves){
			System.out.println(elem+" - "+dic.get(elem));
		}
		
		
		//Recorrer el mapa con un objeto Entry
		for(Entry<String, String> elem: dic.entrySet()){
			System.out.println("Clave: "+elem.getKey()+
								"\nValor: "+elem.getValue());
		}
		
		
		//Idem al apartado anterior pero en un conjunto ordenado sin distinguir entre mayusculas y minusculas.
//		SortedSet<String> claves2 = (SortedSet<String>)(dic.keySet());
//		System.out.println(claves2);
		
		//Obteer las claves en un conjunto ordenado sin distinguir entre mayusculas y minusculas, en el constructor 
		// de la nueva coleccion especificaré la forma de ordenar con la ayuda de comparator
		SortedSet<String> clavesOrden2 = new TreeSet<>(
				(o1,o2) -> o1.compareToIgnoreCase(o2));
		
		System.out.println("Ordenacion ignorando mayusculas y minusculas");
		
		clavesOrden2.addAll(dic.keySet());
		
		System.out.println(clavesOrden2);
		
		
		//Crea otra coleccion con los valores del mapa
		LinkedList<String> valores = new LinkedList<>(dic.values());
		System.out.println("Valores sin ordenar");
		System.out.println(valores);
		
		System.out.println("Valores ordenados");
		valores.sort(null);
		System.out.println(valores);
		
		//ahora lo voy a ordenar ignorando mayusculas y minusculas QUEDA PENDIENTE
		
		
		
		
		
	}

}
