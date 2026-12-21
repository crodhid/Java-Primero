package ejercicio06;

import java.util.Comparator;

public class OrdenaApe1Dni implements Comparator<Alumno>{

	//Metodo que me ordena por apellidos y dni de forma ascendente
	@Override
	public int compare(Alumno o1, Alumno o2) {

		int comparar = o1.getApellido1().compareTo(o2.getApellido1());
		if (comparar != 0) { //el apellido 1 es diferente
			return comparar;
		}
		return o1.getDni().compareTo(o2.getDni());
		
	}
	
	
}
