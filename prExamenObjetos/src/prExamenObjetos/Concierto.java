package prExamenObjetos;

public class Concierto extends Espectaculo{

	private boolean giraInternacional;

	public Concierto(String titulo, Organizador or, Lugar l1, int duracionMin, boolean giraInternacional) {
		super(titulo, or, l1, duracionMin);
		this.giraInternacional = giraInternacional;
	}

	public boolean isGiraInternacional() {
		return giraInternacional;
	}

	public void setGiraInternacional(boolean giraInternacional) {
		this.giraInternacional = giraInternacional;
	}
	
	@Override
	public double impuestoLocal() {
		return super.impuestoLocal() *1.2;
	}

	@Override
	double calcularPrecioBaseEntrada() {
		double precioBase = 0;
		if ((super.getL1().getCosteAlquiler() + impuestoLocal()) > 10000 ) {
			precioBase += 25;
		}else {
			precioBase += 20;
		}
		
		if (giraInternacional) {
			precioBase += 5;
		}
		return precioBase;
	}
	
	@Override
	public String toString() {
		return super.toString() +
				"\n\tConcierto de gira internacional: " + (this.giraInternacional?"SI":"NO");
	}
}
