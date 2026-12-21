package prExamenA;

import java.util.ArrayList;
import java.util.List;

public class AgendaTalleres {

	// Listas de datos para la generación aleatoria
	private static final String[] NOM_TALLER = 
		{"Taller de Java", "Cosplay 101", "Arduino Avanzado", "Pixel Art", "Unity 3D", "Seguridad Web", "Historia del comic"};
	
	private static final String[] PONENTES = 
		{"Marina Molina", "Iñigo González", "Susan Japón", "Miriam García", "Frank Santaolalla", "Pepe Ferrer"};

	/**
	 * Variables de instancia
	 */
	private Taller[][] matrizTalleres;

	/**
	 * Constructor rellenando los talleres con los datos randoms teniendo la probabilidad de que no se genere
	 */
	public AgendaTalleres() {
		int numProbabilidad = 0;
		matrizTalleres = new Taller [5][6];
		
		for (int i = 0; i < matrizTalleres.length; i++) {
			for (int j = 0; j < matrizTalleres[i].length; j++) {
				numProbabilidad = (int) (Math.random()*100+1);
				if (numProbabilidad>70) {
					matrizTalleres[i][j] = null;
				}else {
					matrizTalleres[i][j] = new Taller(NOM_TALLER[(int) (Math.random()*NOM_TALLER.length-1)], 
							PONENTES[(int) (Math.random()*PONENTES.length-1)], 
							EnumTematica.values()[(int) (Math.random()*5-1)], 
							(int) (Math.random()*21+10));
				}
			}
		}
		
	}
	
	
	
	/**
	 * Get y set
	 * @return
	 */
	public Taller[][] getMatrizTalleres() {
		return matrizTalleres;
	}




	public void setMatrizTalleres(Taller[][] matrizTalleres) {
		this.matrizTalleres = matrizTalleres;
	}




	/**
	 * Método que asigna un taller a un dia y a una franja en concreto siempre y cuando no haya nada dentro
	 * @param dia
	 * @param franja
	 * @param t
	 * @return
	 */
	public boolean asignarTaller(int dia, int franja, Taller t) {
		if (matrizTalleres[dia-1][franja-1] == null) {
			return false;
		}else {
			matrizTalleres[dia-1][franja-1] = t;
			return true;
		}
	}
	
	/**
	 * To string controlando los que estan en null
	 */
	@Override
	public String toString() {
		String cad = " * * * INFORMACIÓN DETALLADA DEL EVENTO * * * \n ";
		int cont = 1;
		for (int i = 0; i < matrizTalleres.length; i++) {
			cad += "Día " + cont +"\n";
			cont++;
			for (int j = 0; j < matrizTalleres[i].length; j++) {
				if (matrizTalleres[i][j]!=null) {
					cad+= "\t" + matrizTalleres[i][j].toString() +"\n";
				}
			}
		}
		return cad;
	}
	
	/**
	 * Generar una lista lineal de cual esta en null y cual no
	 * @return
	 */
	public String generarInformeOcupacion() {
		String cad = "* * * ESTADO ACTUAL DE LA AGENDA * * * \n";
		int cont = 1;
		for (int i = 0; i < matrizTalleres.length; i++) {
			cad+= "Día " + cont + ": ";
			cont++;
			for (int j = 0; j < matrizTalleres[i].length; j++) {
				if (matrizTalleres[i][j] == null) {
					cad += "[---] " ;
				}else {
					cad += "[" + matrizTalleres[i][j].getNombreTaller() +"] ";
				}
				
			}
			cad+= "\n";
		}
		return cad;
	}
	
	/**
	 * Método al cual le llega una temática y tengo que sacar todos los talleres que coincidan con esa temática
	 * @param t
	 * @return
	 */
	public List<Taller> buscarTalleresPorTematica(EnumTematica t){
		List<Taller> listaOrdenadaPorOrdenNatural = new ArrayList<>();
		
		for (int i = 0; i < matrizTalleres.length; i++) {
			for (int j = 0; j < matrizTalleres[i].length; j++) {
				if (matrizTalleres[i][j] != null) {
					if (matrizTalleres[i][j].getTematica().equals(t)) {
					listaOrdenadaPorOrdenNatural.add(matrizTalleres[i][j]);
				}
				}
				
			}
		}
		listaOrdenadaPorOrdenNatural.sort(null);
		return listaOrdenadaPorOrdenNatural;
		
	}
	
	
}
