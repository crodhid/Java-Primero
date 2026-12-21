package EjercicioPublicaciones;

public interface Prestable {

	
	public void presta();
	public void devuelve();
	public void estaPrestado();
	default public void metodoX() {
		System.out.println("Hola mundo");
	}
}
