package prExamenA;

import java.util.Comparator;

public class OrdenGestionEvento implements Comparator<Asistente>{

	/**
	 * Orden hecho por mi que compara
	 * 1. Fecha inscripcion
	 * 2. Nombre
	 * 3. DNI
	 */
	@Override
	public int compare(Asistente o1, Asistente o2) {
		int comparar = o1.getFechaInscripcion().compareTo(o2.getFechaInscripcion());
		if (comparar != 0) {
			return comparar;
		}
		
		comparar = o1.getNombre().compareTo(o2.getNombre());
		if (comparar != 0) {
			return comparar;
		}
		
		return o1.getDNI().compareTo(o2.getDNI());
	}

}
