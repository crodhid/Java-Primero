package ejercicio01;

import java.util.*;

public class Ejercicio01 {

	public static void main(String[] args) {
		//Creo mi coleccion parametrizada a Object para meterle varios objetos
		Collection<Object> miColeccion = new ArrayList<Object>() ;
		
		//Relleno la coleccion
		miColeccion.add("Hola");
		miColeccion.add("me");
		miColeccion.add("llamo");
		miColeccion.add("Cristian");
		miColeccion.add('a');
		miColeccion.add('b');
		miColeccion.add('c');
		miColeccion.add('d');
		miColeccion.add(12);
		miColeccion.add(45);
		miColeccion.add(56);
		miColeccion.add(124);
		miColeccion.add(124.6);
		miColeccion.add(124.006);
		miColeccion.add(124.121212);
		miColeccion.add(new Libro("Pepe", "Campos", true));
		miColeccion.add(new Libro("Jose", "Aceitunas", false));
		miColeccion.add(new Libro("Antonio", "Tomates", true));
		
		//Pruebo a mostrar la coleccion primero del tiron
		System.out.println("\nTo string normal");
		System.out.println(miColeccion);
		
		System.out.println("\nForEach");
		for (Object elem : miColeccion) {
			System.out.println(elem);
		}
		
		//Creo el objeto iterator para recorrerla
		Iterator<Object> it = miColeccion.iterator();
		
		System.out.println("\nIterator");
		while (it.hasNext()) {
			System.out.println(it.next());
		}
		
		//Recorro la coleccion con el iterator dentro de un for
		for(Iterator<Object> it2 = miColeccion.iterator(); it2.hasNext();) {
			System.out.println(it2.next());
		}
		
		//Buscar un titulo de los libros que he añadido y cambiarselo a mayuscula
		for (Object elem2 : miColeccion) {
			if (elem2 instanceof Libro) {
				((Libro) elem2).setTitulo(((Libro) elem2).getTitulo().toUpperCase());
			}
		}
		
		System.out.println(miColeccion.contains("1"));
		System.out.println(miColeccion.contains(new Libro("Antonio", "Tomates", true)));
		
		//Probando el metodo remove
		if (miColeccion.remove("Hola")) {
			System.out.println("Hola ha sido borrado");
		}else {
			System.out.println("Hola no ha sido borrado");
		}
		
		
		//Creo una coleccion tipo list ahora
		List<Integer> miLista = new ArrayList<>();
		//La relleno de numeros 
		miLista.add(100);
		miLista.add(4);
		miLista.add(7);
		miLista.add(89);
		miLista.add(25);
		miLista.add(46);
		miLista.add(87);
		//Elimino el numero 100
		
		//La recorro como si fuera un array y borro el 100 buscandolo como indice
		for (int cont = 0; cont < miLista.size(); cont++) {
				if (miLista.get(cont) == 100) {
					miLista.remove(cont);
				}
			}
		
		//Ahora borro el 46 casteandolo a objeto
		miLista.remove(Integer.valueOf(46));
		
		
		
		//la muestro para verla sin el 100
		
		for (Integer elem3 : miLista) {
			System.out.println(elem3);
		}
		
		//ordeno la lista con mi propio comparator, lo he hecho para que sea descendente
		miLista.sort(new OrdenPropio());
		
		System.out.println(miLista.toString());
		
		//ordeno la lista con el sort de las propias listas que coge el orden natural
		miLista.sort(null);
		System.out.println(miLista);
		
		}
	}
	

