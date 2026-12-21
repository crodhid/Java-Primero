package prEjemplosColecciones;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class Ejemplo {

	public static void main(String[] args) {
		
		LinkedList<Integer> misNumeros = new LinkedList<Integer>();
	
		misNumeros.add(1);
		misNumeros.add(1);
		misNumeros.add(1);
		misNumeros.add(1);
		misNumeros.add(1);
		misNumeros.add(1);
		misNumeros.add(1);
		misNumeros.add(1);
		misNumeros.add(1);
		
		System.out.println(misNumeros.toString()); 
		
		
		//Lista parametrizada a Object
		List<Object> listaObjetos = new ArrayList<Object>();
		
		listaObjetos.add("hola");
		listaObjetos.add('a');
		listaObjetos.add(24);
		listaObjetos.add(false);
		listaObjetos.add(new Cuenta("2554-9632", "Cristian Rodríguez", 879, 5000));
		
		System.out.println(listaObjetos);
		
		for(Object elem: listaObjetos) {
			System.out.println(elem  );
			if (elem instanceof Cuenta)   //esto hace que me mira si el nombre de la clase es cuenta
				System.out.println(((Cuenta) elem).getNomTitular());
			}
		
		System.out.println("La recorro con un iterator");
		Iterator<Object> it = listaObjetos.iterator();

		while (it.hasNext()) {
			System.out.println(it.next());
				
			}
		}
		
	}
	

