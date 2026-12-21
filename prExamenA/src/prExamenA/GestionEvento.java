package prExamenA;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;

public class GestionEvento {
	
	private SortedSet<Asistente> listaAsistentes;

	/**
	 * Inicializo mi lista y le digo el orden que quiero que siga
	 */
	public GestionEvento() {
		listaAsistentes = new TreeSet<>(new OrdenGestionEvento());
	}

	/**
	 * Getter and setter
	 * @return
	 */
	public SortedSet<Asistente> getListaAsistentes() {
		return listaAsistentes;
	}

	public void setListaAsistentes(SortedSet<Asistente> listaAsistentes) {
		this.listaAsistentes = listaAsistentes;
	}
	
	
	/**
	 * Método para añadir un asistente al evento
	 * @param asis
	 * @return
	 */
	public boolean añadeInscripcion(Asistente asis) {
		return listaAsistentes.add(asis);
	}
	
	/**
	 * Este comprueba directamente llegandole el objeto
	 * @param asis
	 * @return
	 */
	public boolean compruebaInscripcion(Asistente asis) {
		return listaAsistentes.contains(asis);
	}
	
	/**
	 * Este comprueba llegandole el dni
	 */
	
	public boolean compruebaInscripcion(String DNI) {
		boolean auxiliar = false;
		Asistente asis = null;
		Iterator<Asistente> it = listaAsistentes.iterator();
		while (it.hasNext() && auxiliar == false) {
			asis = it.next();
			if (asis.getDNI().equals(DNI)) {
				auxiliar = true;
			}
		}
		if (auxiliar) {
			return true;
		}else {
			return false;
		}
	}
	
	/**
	 * Método para borrar una inscripción, este borra directamente con el objeto
	 */
	public boolean borraInscripcion(Asistente asis) {
		return listaAsistentes.remove(asis);
	}
	
	/**
	 * Método para borrar pero esta vez con el dni
	 */
	public Asistente borraInscripcion(String DNI) {
		boolean auxiliar = false;
		Asistente asis = null;
		Iterator<Asistente> it = listaAsistentes.iterator();
		while (it.hasNext() && auxiliar == false) {
			asis = it.next();
			if (asis.getDNI().equals(DNI)) {
				it.remove();
				auxiliar = true;
				
			}
		}
		if (auxiliar) {
			return asis;
		}else {
			return null;
		}
	}
	
	
	/**
	 * Método para inscribir a un usuario a 3 eventos aleatorios
	 */
	public List<Taller> inscripcionAleatoria(Asistente a, AgendaTalleres agenda){
		List<Taller> listaTalleres = new ArrayList<>();
		int cont = 0;
		int dia = 0, hora = 0;
		if (!compruebaInscripcion(a)) {
			return null;
		}else {
			while (cont != 3) {
				dia = (int) (Math.random()*5);
			hora = (int) (Math.random()*6);
			if (agenda.getMatrizTalleres()[dia][hora] != null) {
				agenda.getMatrizTalleres()[dia][hora].admitirAlumno(a);
				cont++;
				listaTalleres.add(agenda.getMatrizTalleres()[dia][hora]);
			}
			}
			
		}
		return listaTalleres;
	}
	
	/**
	 * Método que ordena la lista de asistentes dependiendo del precio de su inscripción
	 * @return
	 */
	public List<Asistente> obtenerListadoPorCaja(){
		List<Asistente> listaOrdenada = new ArrayList<>(listaAsistentes);
		listaOrdenada.sort(new OrdenListadoPorCajaMayorAMenor());
		return listaOrdenada;
		
	}
	
	/**
	 * Método que me devuelve los ingresos totales de todos los asistentes que hay
	 * @return
	 */
	public double getIngresosTotales() {
		double total = 0;
		for (Asistente asis : listaAsistentes) {
			total += asis.calculaPrecioInscripcion();
		}
		return total;
	}
	
	@Override
	public String toString() {
		String cad = "--- RESUMEN GEEKCON ---"+
					"\nTotal asistentes: " + listaAsistentes.size() +
					"\nIngresos totales: " + getIngresosTotales();
		
		for (Asistente asistente : obtenerListadoPorCaja()) {
			cad+= "\n\t" + asistente.getNombre() + " - " + asistente.calculaPrecioInscripcion() +"€";
		}
		return cad;
	}
	
}
