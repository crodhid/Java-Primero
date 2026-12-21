package prPracVinos;

public class Vinos {
	
	/*Variables de clase*/
	
	final static double IMPUESTO1;
	final static double IMPUESTO2;
	
	static {
		IMPUESTO1 = 38.48;
		IMPUESTO2 = 64.13;
	}

	private String nombre, tipo;
	private Cosecha c1;
	private Enólogo e1;
	private int maduracion, graduacion;


	public Vinos(String nombre, String tipo, Cosecha c1, Enólogo e1, int maduracion, int graduacion) {
		super();
		this.nombre = nombre;
		this.tipo = tipo;
		this.c1 = c1;
		this.e1 = e1;
		this.maduracion = maduracion;
		this.graduacion = graduacion;
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public String getTipo() {
		return tipo;
	}


	public void setTipo(String tipo) {
		this.tipo = tipo;
	}


	public Cosecha getC1() {
		return c1;
	}


	public void setC1(Cosecha c1) {
		this.c1 = c1;
	}


	public Enólogo getE1() {
		return e1;
	}


	public void setE1(Enólogo e1) {
		this.e1 = e1;
	}


	public int getMaduracion() {
		return maduracion;
	}


	public void setMaduracion(int maduracion) {
		this.maduracion = maduracion;
	}


	public int getGraduacion() {
		return graduacion;
	}


	public void setGraduacion(int graduacion) {
		this.graduacion = graduacion;
	}


	public String clasificaVino () {

		if (this.tipo.equalsIgnoreCase("Tinto")) {
			if (this.maduracion < 24) {
				return "Joven";
			} else if (this.maduracion >= 36) {
				return "Reserva";
			} else if (this.maduracion >= 60) {
				return "Gran Reserva";
			} else {
				return "crianza";
			}
		} else if (this.tipo.equalsIgnoreCase("Rosado") || this.tipo.equalsIgnoreCase("Blanco")) {
			if (this.maduracion < 18) {
				return "Joven";
			} else if (this.maduracion >= 18) {
				return "Reserva";
			}else if (this.maduracion >= 24) {
				return "Gran Reserva"; 
			} else {
				return "crianza";
			}
		} else {
			return "Tipo de vino desconocido";
		}
	}
	
	
	public double precioBruto() {
		double total = 0;
		total += (0.1 * maduracion);
		if (c1.getTipoUva().equalsIgnoreCase("blanca")) {
			total += 1.2;
		}else {
			total += 1.5;
		}
		if (c1.getTipoRecogida().equalsIgnoreCase("Manual")) {
			total += 3;
		}else {
			total += 0.5;
		}
		
		total += (e1.getMinuta() * 0.03);
		return total;
		
	}
	
	public double precioFinal() {
		double total = precioBruto();
		total = total* 1.21;
		if (this.graduacion < 15) {
			total += MetodosClase.convierteImpuestoHectolitrosALitro(IMPUESTO1);
		}else {
			total += MetodosClase.convierteImpuestoHectolitrosALitro(IMPUESTO2);
		}
		
		return total;
	}

	@Override
	public String toString() {
		return "Vino: " + this.nombre + " - " + this.tipo + " " + this.clasificaVino()+
				"\n\t" + c1.toStringLineal() +
				"\n\tEnólogo: " + e1.getNombre() +
				"\n\tMaduración en meses: " + this.maduracion +
				"\n\tGraduación: " + this.graduacion + " grados"+
				"\n\tPrecio bruto: " + MetodosClase.desgloseDinero(precioBruto()) + 
				"\n\tPrecio venta: " + MetodosClase.desgloseDinero(precioFinal());
	}
	
}
