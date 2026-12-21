package EjercicioPublicaciones;

public class Publicacion {

	private String isbn, titulo, añoPublicacion;

	public Publicacion(String isbn, String titulo, String añoPublicacion) {
		super();
		this.isbn = isbn;
		this.titulo = titulo;
		this.añoPublicacion = añoPublicacion;
	}

	public String getIsbn() {
		return isbn;
	}

	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getAñoPublicacion() {
		return añoPublicacion;
	}

	public void setAñoPublicacion(String añoPublicacion) {
		this.añoPublicacion = añoPublicacion;
	}
	
	@Override
	public String toString() {
		return "La " + getClass().getSimpleName() + " con ISBN: " + this.isbn + 
				"\nCuyo título es: " + this.titulo + 
				"\nFue publicado en el año: " + this.añoPublicacion;
	}
}
