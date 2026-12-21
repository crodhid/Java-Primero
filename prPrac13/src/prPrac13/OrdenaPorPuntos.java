package prPrac13;

import java.util.Comparator;

public class OrdenaPorPuntos implements Comparator<Equipo>{

	
	/**
	 * Método que me ordena por:
	 * 1. Puntos
	 * 2. Diferencia de goles
	 * 3. Nombre
	 */
	@Override
	public int compare(Equipo o1, Equipo o2) {
		int comparar = o1.calculaPuntos() - o2.calculaPuntos();
		if (comparar != 0) {
			return comparar;
		}
		
		comparar = (o1.getGolesMarcados() - o1.getGolesRecibidos()) - (o2.getGolesMarcados() -o2.getGolesRecibidos());
		if (comparar != 0) {
			return comparar;
		}
		
		return o1.getNombreEquipo().compareToIgnoreCase(o2.getNombreEquipo());
		
	}

	
	
}
