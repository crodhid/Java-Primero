package prPracAñoPasado;

public class Reserva {

	private Cliente c1;
	private Vehiculo v1;
	private int numDiasAlquiler;
	private boolean seguro;
	
	public Reserva(Cliente c1, Vehiculo v1, int numDiasAlquiler, boolean seguro) {
		super();
		this.c1 = c1;
		this.v1 = v1;
		this.numDiasAlquiler = numDiasAlquiler;
		this.seguro = seguro;
	}

	public Cliente getC1() {
		return c1;
	}

	public void setC1(Cliente c1) {
		this.c1 = c1;
	}

	public Vehiculo getV1() {
		return v1;
	}

	public void setV1(Vehiculo v1) {
		this.v1 = v1;
	}

	public int getNumDiasAlquiler() {
		return numDiasAlquiler;
	}

	public void setNumDiasAlquiler(int numDiasAlquiler) {
		this.numDiasAlquiler = numDiasAlquiler;
	}

	public boolean isSeguro() {
		return seguro;
	}

	public void setSeguro(boolean seguro) {
		this.seguro = seguro;
	}
	
	public double precioTotalPorAlquiler() {
		double total = v1.getPrecioAlquilerPorDia() * numDiasAlquiler;
		if (v1.impuestos() > 100) {
			total += 10;
		}else {
			total += 5;
		}
		
		if (seguro) {
			total = total *1.20;
		}
		if (c1.isVip()) {
			total = total *0.9;
		}
		
		return total;
	}
	
	@Override
	public boolean equals(Object ob) {
		Reserva cta = (Reserva) ob;
		return (this.c1.equals(cta.c1) && 
				this.v1.equals(cta.v1) && 
				this.numDiasAlquiler == cta.numDiasAlquiler);
	}
	
	
	@Override
	public String toString() {
		return getClass().getSimpleName() + ": " + c1.getNombre() + 
				" (DNI: " + c1.getDni() +") ha alquilado un " + v1.getModelo() +
				" por " + this.numDiasAlquiler +". Precio total: " + this.precioTotalPorAlquiler() +"€";
	}
	
	
	public String toStringDetallado() {
		return getClass().getSimpleName().toUpperCase() + ": Precio final: " + this.precioTotalPorAlquiler() +"€"+
				"\n\tCliente:" + c1.toString() +
				"\n\t" + v1.toString() +
				"\n\tDías del alquiler: " + this.numDiasAlquiler +
				"\n\tSeguro adicional: " + (this.seguro?"SI":"NO");
	}
	
}
