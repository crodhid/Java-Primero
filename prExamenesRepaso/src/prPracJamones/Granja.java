package prPracJamones;

public class Granja {
	
	private String nombre;
	private boolean denominacionOrigen;
	private double precioArrobaCarne;
	
	public Granja(String nombre, boolean denominacionOrigen, double precioArrobaCarne) {
		super();
		this.nombre = nombre;
		this.denominacionOrigen = denominacionOrigen;
		this.precioArrobaCarne = precioArrobaCarne;
	}

	public Granja(String nombre) {
		super();
		this.nombre = nombre;
		this.denominacionOrigen = false;
		this.precioArrobaCarne = 15;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public boolean isDenominacionOrigen() {
		return denominacionOrigen;
	}

	public void setDenominacionOrigen(boolean denominacionOrigen) {
		this.denominacionOrigen = denominacionOrigen;
	}

	public double getPrecioArrobaCarne() {
		return precioArrobaCarne;
	}

	public void setPrecioArrobaCarne(double precioArrobaCarne) {
		this.precioArrobaCarne = precioArrobaCarne;
	}
	
	
	@Override
	public String toString() {
		return this.nombre + ", " + (this.denominacionOrigen?"Con denominación de origen":"Sin denominación de origen") + 
				" - Precio base @: " + this.precioArrobaCarne;
	}
	
}
