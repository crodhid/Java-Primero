package EjercicioPublicaciones;

public class Libro extends Publicacion implements Prestable{

	private boolean prestado;

	public Libro(String isbn, String titulo, String añoPublicacion) {
		super(isbn, titulo, añoPublicacion);
		this.prestado = false;
	}

	public boolean isPrestado() {
		return prestado;
	}

	public void setPrestado(boolean prestado) {
		this.prestado = prestado;
	}

	@Override
	public void presta() {
		prestado = true;
	}

	@Override
	public void devuelve() {
		prestado = false;
	}

	@Override
	public void estaPrestado() {
		System.out.println(prestado==true?"El libro está prestado":"El libro no está prestado");
	}
	
	@Override
	public String toString() {
		return super.toString() + "\n" + (prestado == true ? "El libro está prestado" : "El libro no está prestado");
	}
	

	
}
