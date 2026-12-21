package EjercicioPublicaciones;

public class Revista extends Publicacion{

	private int numRevista;

	public Revista(String isbn, String titulo, String añoPublicacion, int numRevista) {
		super(isbn, titulo, añoPublicacion);
		this.numRevista = numRevista;
	}

	public int getNumRevista() {
		return numRevista;
	}

	public void setNumRevista(int numRevista) {
		this.numRevista = numRevista;
	}
	
	
	@Override
	public String toString() {
		return super.toString() + "\nNúmero de revista: " + this.numRevista;
	}
	
}
