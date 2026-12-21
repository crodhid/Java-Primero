package prExamenA;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Taller implements Comparable<Taller>{

	/**
	 * Variables de instancia
	 */
	private String nombreTaller, ponente;
	private EnumTematica tematica;
	private int numMaximoAsistencia;
	private List<Asistente> listaAsistentes;
	
	/**
	 * Constructor
	 * @param nombreTaller
	 * @param ponente
	 * @param tematica
	 * @param numMaximoAsistencia
	 * @param listaAsistentes
	 */
	public Taller(String nombreTaller, String ponente, EnumTematica tematica, int numMaximoAsistencia) {
		super();
		this.nombreTaller = nombreTaller;
		this.ponente = ponente;
		this.tematica = tematica;
		this.numMaximoAsistencia = numMaximoAsistencia;
		this.listaAsistentes = new ArrayList<>();
	}

	//Getters and setters
	public String getNombreTaller() {
		return nombreTaller;
	}

	

	public void setNombreTaller(String nombreTaller) {
		this.nombreTaller = nombreTaller;
	}

	public String getPonente() {
		return ponente;
	}

	public void setPonente(String ponente) {
		this.ponente = ponente;
	}

	public EnumTematica getTematica() {
		return tematica;
	}

	public void setTematica(EnumTematica tematica) {
		this.tematica = tematica;
	}

	public int getNumMaximoAsistencia() {
		return numMaximoAsistencia;
	}

	public void setNumMaximoAsistencia(int numMaximoAsistencia) {
		this.numMaximoAsistencia = numMaximoAsistencia;
	}

	public List<Asistente> getListaAsistentes() {
		return listaAsistentes;
	}

	public void setListaAsistentes(List<Asistente> listaAsistentes) {
		this.listaAsistentes = listaAsistentes;
	}
	
	/**
	 * Método que añade un alumno a la lista, si este alumno ya esta dentro o no quedan plazas no se podra admitir
	 * @return
	 */
	public boolean admitirAlumno(Asistente asis) {
		if (numMaximoAsistencia == 0) {
			return false;
		}
		
		if (listaAsistentes.contains(asis)) {
			return false;
		}
		numMaximoAsistencia--;
		return listaAsistentes.add(asis);
	}
	
	@Override
	public String toString() {
		return nombreTaller + ", Ponente: " + ponente +", " + tematica + " (" +numMaximoAsistencia + " plazas)";
	}
	
	public String toStringDetallado() {
		String cad = toString() + "\n\tAlumnos inscritos en este taller: ";
		if (listaAsistentes.isEmpty()) {
			cad+= "No hay alumnos inscritos todavía";
		}else {
			for (Asistente asis : listaAsistentes) {
				cad+= "\n\t- " + asis.getNombre() + " (" + asis.getDNI() +")";
			}
		}
		return cad;
	}

	/**
	 * Equals y hashcode
	 */
	@Override
	public int hashCode() {
		return Objects.hash(nombreTaller, ponente);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Taller other = (Taller) obj;
		return Objects.equals(nombreTaller, other.nombreTaller) && Objects.equals(ponente, other.ponente);
	}

	/**
	 * Orden natural
	 */
	@Override
	public int compareTo(Taller o) {
		int comparar = this.nombreTaller.compareTo(o.getNombreTaller());
		if (comparar != 0) {
			return comparar;
		}
		
		return this.ponente.compareTo(o.getPonente());
	}
	
}
