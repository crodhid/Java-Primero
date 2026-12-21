package ejercicio03;

import java.util.Comparator;
import java.util.Objects;

public class Libro implements Comparator<Libro>{

	private String autor, titulo;
	private boolean estado;
	
	
	public Libro(String autor, String titulo, boolean estado) {
		super();
		this.autor = autor;
		this.titulo = titulo;
		this.estado = estado;
	}


	public String getAutor() {
		return autor;
	}


	public void setAutor(String autor) {
		this.autor = autor;
	}


	public String getTitulo() {
		return titulo;
	}


	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}


	public boolean isEstado() {
		return estado;
	}


	public void setEstado(boolean estado) {
		this.estado = estado;
	}


	@Override
	public String toString() {
		return "El autor del libro: " + this.autor + 
				"\n El título del libro es:" + this.titulo + 
				"\n " + (this.estado ?"El libro está en la biblioteca":"El libro no está en la biblioteca");
	}


	@Override
	public int hashCode() {
		return Objects.hash(autor, titulo);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Libro other = (Libro) obj;
		return autor.equalsIgnoreCase(other.getAutor()) && titulo.equalsIgnoreCase(other.getTitulo());
	}


	@Override
	public int compare(Libro o1, Libro o2) {
		// TODO Auto-generated method stub
		return 0;
	}


	
	
	
	
	
	
}
