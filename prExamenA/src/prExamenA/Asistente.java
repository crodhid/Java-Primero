package prExamenA;

import java.time.LocalDate;
import java.util.Objects;

public abstract class Asistente {

	/**
	 * Variables de instancia
	 */
	private String DNI, nombre;
	private LocalDate fechaNacimiento, fechaInscripcion;


	/**
	 * Constructor con String en fechas
	 * @param dNI
	 * @param nombre
	 * @param fechaNacimiento
	 * @param fechaInscripcion
	 */
	public Asistente(String dNI, String nombre, String fechaNacimiento, String fechaInscripcion) {
		super();
		DNI = dNI;
		this.nombre = nombre;
		this.fechaNacimiento = LibFechas8.convierteStringToLocalDate(fechaNacimiento);
		this.fechaInscripcion = LibFechas8.convierteStringToLocalDate(fechaInscripcion);
	}


	/**
	 * Getters and Setters
	 */
	
	public String getDNI() {return DNI;}

	public void setDNI(String dNI) {DNI = dNI;}

	public String getNombre() {return nombre;}

	public void setNombre(String nombre) {this.nombre = nombre;}

	public LocalDate getFechaNacimiento() {return fechaNacimiento;}


	public void setFechaNacimiento(LocalDate fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}


	public LocalDate getFechaInscripcion() {
		return fechaInscripcion;
	}


	public void setFechaInscripcion(LocalDate fechaInscripcion) {
		this.fechaInscripcion = fechaInscripcion;
	}

	/**
	 * Método que calcula la base a seguir para los distintos asistentes controlando si es mayor de edad o no
	 * para aplicarle el descuento
	 * @return
	 */
	abstract double calculaPrecioInscripcion();

	
	/**
	 * Equals y hashcode por DNI
	 */
	
	@Override
	public int hashCode() {
		return Objects.hash(DNI);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Asistente other = (Asistente) obj;
		return Objects.equals(DNI, other.DNI);
	}
	
	
	/**
	 * ToString
	 */
	@Override
	public String toString(){
		return getClass().getSimpleName() +
				"\n\tCoste de la inscripción: " + calculaPrecioInscripcion() + "€"+
				"\n\tNombre: " + nombre + " (" + DNI +")"+
				"\n\tFecha inscripción: " + LibFechas8.getFechaFull(fechaInscripcion) +
				"\n\tEdad: " + LibFechas8.getEdad(fechaNacimiento) + " años";
	}


	


}
