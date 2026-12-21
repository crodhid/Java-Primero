package prExamenObjetos;

public class Lugar {

	private String nombre;
	private int aforo, costeAlquiler;
	public Lugar(String nombre, int aforo, int costeAlquiler) {
		super();
		this.nombre = nombre;
		this.aforo = aforo;
		this.costeAlquiler = costeAlquiler;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public int getAforo() {
		return aforo;
	}
	public void setAforo(int aforo) {
		this.aforo = aforo;
	}
	
	
	public int getCosteAlquiler() {
		return costeAlquiler;
	}
	public void setCosteAlquiler(int costeAlquiler) {
		this.costeAlquiler = costeAlquiler;
	}
	@Override
	public String toString() {
		return this.nombre + ", " + this.aforo + " localidades, coste alquiler: " + this.costeAlquiler + "€";
	}
}
