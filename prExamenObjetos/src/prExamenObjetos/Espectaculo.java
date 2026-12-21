package prExamenObjetos;


public abstract class Espectaculo {

	private String titulo;
	private Organizador or;
	private Lugar l1;
	private int duracionMin;

	public Espectaculo(String titulo, Organizador or, Lugar l1, int duracionMin) {
		super();
		this.titulo = titulo;
		this.or = or;
		this.l1 = l1;
		this.duracionMin = duracionMin;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public Organizador getOr() {
		return or;
	}

	public void setOr(Organizador or) {
		this.or = or;
	}

	public Lugar getL1() {
		return l1;
	}

	public void setL1(Lugar l1) {
		this.l1 = l1;
	}

	public int getDuracionMin() {
		return duracionMin;
	}

	public void setDuracionMin(int duracionMin) {
		this.duracionMin = duracionMin;
	}


	public double impuestoLocal() {
		double total = 0;
		if (l1.getAforo() < 500) {
			total += 200;
		}else if (l1.getAforo() <= 1000) {
			total += 400;
		}else {
			total += 600;
		}
		return total;
	}

	@Override
	public boolean equals(Object ob) {
		Espectaculo cta = (Espectaculo) ob;
		return (this.titulo.equals(cta.getTitulo()) && 
				(or.getCif().equals(cta.getOr().getCif())) &&
				(l1.getNombre().equals(cta.getL1().getNombre())) &&
				(l1.getAforo() == cta.getL1().getAforo()));
	}

	//metodo abstracto para calcular impuesto
	abstract double calcularPrecioBaseEntrada();

	@Override
	public String toString() {
		return getClass().getSimpleName() + 
				"\n\tTítulo: " + this.titulo +
				"\n\tOrganizador: "  + or +
				"\n\tLugar: " + l1 +
				"\n\tImpuestos locales: " + impuestoLocal() +
				"\n\tPrecio base entradas: " + calcularPrecioBaseEntrada() +
				"\n\tDuración: " + Utilidades.formateaDuracion(this.duracionMin);
	}
}
