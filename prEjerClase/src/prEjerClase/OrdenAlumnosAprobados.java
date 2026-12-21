package prEjerClase;

import java.util.Comparator;

public class OrdenAlumnosAprobados implements Comparator<Alumno>{

	@Override
	public int compare(Alumno o1, Alumno o2) {
		
		int cmpNota = Float.compare(o2.getNotaMedia(), o1.getNotaMedia());
		if (cmpNota != 0) {
			return cmpNota;
		}
		
		int cmpApellido = o1.getApellido().compareTo(o2.getApellido());
		if (cmpApellido != 0) {
			return cmpApellido;
		}
		
		return o1.getNombre().compareTo(o2.getNombre());
		
		
	}

	/**
	 * Esto seria de forma anonima
	 */
//	Collections.sort(listaAlumnos, new Comparator<Alumno>() {
//	    @Override
//	    public int compare(Alumno o1, Alumno o2) {
//	        int cmpNota = Float.compare(o2.getNotaMedia(), o1.getNotaMedia());
//	        if (cmpNota != 0) {
//	            return cmpNota;
//	        }
//
//	        int cmpApellido = o1.getApellido().compareTo(o2.getApellido());
//	        if (cmpApellido != 0) {
//	            return cmpApellido;
//	        }
//
//	        return o1.getNombre().compareTo(o2.getNombre());
//	    }
//	});
	
}
