package prExamenObjetos;

public class Entrada {

	private int numEntrada;
	private Espectaculo e1;
	private String tipoEntrada;
	
	public Entrada(int numEntrada, Espectaculo e1, String tipoEntrada) {
		super();
		this.numEntrada = numEntrada;
		this.e1 = e1;
		this.tipoEntrada = tipoEntrada;
	}

	public int getNumEntrada() {
		return numEntrada;
	}

	public void setNumEntrada(int numEntrada) {
		this.numEntrada = numEntrada;
	}

	public Espectaculo getE1() {
		return e1;
	}

	public void setE1(Espectaculo e1) {
		this.e1 = e1;
	}

	public String getTipoEntrada() {
		return tipoEntrada;
	}

	public void setTipoEntrada(String tipoEntrada) {
		this.tipoEntrada = tipoEntrada;
	}
	
	
	public double costoFinal() {
		double total = e1.calcularPrecioBaseEntrada();
		if (this.tipoEntrada.equalsIgnoreCase("reducida")) {
			total = total *0.2;
		}
		
		if (this.tipoEntrada.equalsIgnoreCase("vip") && e1.getOr().isVIP()) {
			total = total * 0.9;
		}
		return total;
	}
	
	public double costoFinal(int tasaConversion) {
		return Utilidades.convertirMoneda(costoFinal(), tasaConversion);
	}
	
	@Override
	public String toString() {
		return getClass().getSimpleName() + " número: " + this.numEntrada +
				"\n\tEspectáculo: " + this.e1.getTitulo() +
				"\n\tLugar: " + this.e1.getL1().getNombre() +
				"\n\tTipo espéctáculo: " + this.e1.getClass().getSimpleName() +
				"\n\tTipo entrada: " + this.tipoEntrada +
				"\n\tPrecio base: " + this.e1.calcularPrecioBaseEntrada() +
				"\n\tPrecio final: " + this.costoFinal();
	}
}
