package prPracVinos;

public class Enólogo {

	private String nombre;
	private int minuta;
	private boolean colegiado;
	public Enólogo(String nombre, int minuta, boolean colegiado) {
		super();
		this.nombre = nombre;
		this.minuta = minuta;
		this.colegiado = colegiado;
	}
	public Enólogo(String nombre, int minuta) {
		super();
		this.nombre = nombre;
		this.minuta = minuta;
		this.colegiado = false;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getMinuta() {
		return minuta;
	}
	public void setMinuta(int minuta) {
		this.minuta = minuta;
	}
	public boolean isColegiado() {
		return colegiado;
	}
	public void setColegiado(boolean colegiado) {
		this.colegiado = colegiado;
	}
	
	@Override
	public String toString() {
		return this.nombre + " - " + this.minuta + " - "+ (this.colegiado?"Colegiado":"No colegiado");
	}
	
}
