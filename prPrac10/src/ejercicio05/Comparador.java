package ejercicio05;

import java.util.Comparator;

public class Comparador implements Comparator<String>{

	/**
	 * Redefinir el metodo compare, para que ordene de forma descendente
	 */
	@Override
	public int compare(String o1, String o2) {
		
		return o2.compareTo(o1); 
	}

}
