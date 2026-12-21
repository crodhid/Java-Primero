package prExamenA;

import java.util.Comparator;

public class OrdenListadoPorCajaMayorAMenor implements Comparator<Asistente>{

	/**
	 * Ordeno por el precio de la inscripción
	 */
	@Override
	public int compare(Asistente o1, Asistente o2) {
		return  Double.compare(o2.calculaPrecioInscripcion(), o1.calculaPrecioInscripcion());
	}

}
