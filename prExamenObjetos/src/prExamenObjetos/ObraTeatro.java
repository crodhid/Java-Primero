package prExamenObjetos;

public class ObraTeatro extends Espectaculo {

	private String genero;

	public ObraTeatro(String titulo, Organizador or, Lugar l1, int duracionMin, String genero) {
		super(titulo, or, l1, duracionMin);
		this.genero = genero;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}
	
	
	@Override
	public double impuestoLocal() {
		if (this.genero.equalsIgnoreCase("musical")) {
			return super.impuestoLocal() *1.1;
		}
		return super.impuestoLocal();
	}

	@Override
	double calcularPrecioBaseEntrada() {
		double total = 18;
		if (this.genero.equalsIgnoreCase("musical")) {
			total += 12;
		}else if (this.genero.equalsIgnoreCase("drama")) {
			total += 3;
		}else if (this.genero.equalsIgnoreCase("comedia")) {
			total += 5;
		}else {
			total += 10;
		}
		return total;
	}
	
	@Override
	public String toString() {
		return super.toString() + 
				"\n\tGénero: " + this.genero;
	}
	
	
}
