package ejercicio02;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class Ejercicio02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Creo mi isla predefinida a objetos de tipo String
		List<String> miLista = new ArrayList<String>();
		
		//Relleno mi cadena
		miLista.add("Hola");
		miLista.add("me");
		miLista.add("llamo");
		miLista.add("Cristian");
		miLista.add("y tengo");
		miLista.add("20 años");
		
		//La recorro con un bucle foreach
		for (String elem : miLista) {
			System.out.print(elem + " ");
		}
		
		System.out.println();
		//Creo el objeto iterator
		Iterator<String> it = miLista.iterator();
		
		System.out.println("Bucle recorrido con iterator");
		while (it.hasNext()) {
			System.out.print(it.next() + " ");
		}

		
		//La recorro con listiterator que va hacia atras
		System.out.println("\n\nOrden inverso con list iterator ");
		for(ListIterator<String> li = miLista.listIterator(miLista.size()); li.hasPrevious();) {
		System.out.println(li.previous());
		}
		
		//Recorro con listiterator modificando la cadena a mayuscula
		ListIterator<String> li = miLista.listIterator(miLista.size());
		String cadena;
		while(li.hasPrevious()) {
			li.set(li.previous().toUpperCase());
		}
		
		System.out.println(miLista);
		
		//Numero del tamaño de nuestra lista
		System.out.println("\nNúmero de elementos de mi lista");
		System.out.println("Mi lista tiene " + miLista.size() + " elementos");
		
		
		//Mostrar posiciones de mi lista
		System.out.println("\nMuestro las posiciones 1, 3 , 5 de mi lista");
		System.out.println(miLista.get(1));
		System.out.println(miLista.get(3));
		System.out.println(miLista.get(5));
		
		
		//Ordeno mi lista de forma ascendente y descendente
		miLista.sort(null);
		System.out.println("\nMi lista ordenada de forma ascendente");
		System.out.println(miLista);
		
		
		//Este metodo dentro de collections hace que se ordene al reves
		Collections.sort(miLista, Collections.reverseOrder());
		System.out.println("\nMi lista ordenada de forma descendente");
		System.out.println(miLista);
		
		
		//Recorro la lista con el iterator pero a la inversa con un metodo de linkedlist
		System.out.println("\nLista recorrida a la inversa con el descendingIterator de la interfaz linkedlist");
		Iterator<String> itInverso = ((LinkedList<String>)miLista).descendingIterator();
		while (itInverso.hasNext()) {
			System.out.println(itInverso.next());
		}
		
		

		
	}

}
