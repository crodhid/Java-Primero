package prPracJamones;

public class Jamon {

	private Cerdos c1;
	private double pesoEnKilos;
	private int mesesCuracion;
	
	public Jamon(Cerdos c1, double pesoEnKilos, int mesesCuracion) {
		super();
		this.c1 = c1;
		this.pesoEnKilos = pesoEnKilos;
		this.mesesCuracion = mesesCuracion;
	}

	public Cerdos getC1() {
		return c1;
	}

	public void setC1(Cerdos c1) {
		this.c1 = c1;
	}

	public double getPesoEnKilos() {
		return pesoEnKilos;
	}

	public void setPesoEnKilos(double pesoEnKilos) {
		this.pesoEnKilos = pesoEnKilos;
	}

	public int getMesesCuracion() {
		return mesesCuracion;
	}

	public void setMesesCuracion(int mesesCuracion) {
		this.mesesCuracion = mesesCuracion;
	}
	
	
	public String categoriaJamon() {
		if (this.mesesCuracion < 9) {
			return "Datos invalidos";
		}else if (this.mesesCuracion <= 12) {
			return "Jamón Bodega";
		}else if (this.mesesCuracion <= 15) {
			return "Jamón Reserva";
		}else {
			return "Jamón Gran Reserva";
		}
	}
	
	
	public double precioKiLo() {
		double total = MetodosClase.obtenPrecioKiloMediantePrecioArroba(c1.calculaPrecio());
		String comparacion = categoriaJamon();
		if (comparacion== "Jamón Bodega") {
			total += 10;
		}else if (comparacion == "Jamón Reserva") {
			total += 20;
		}else if (comparacion == "Jamón Gran Reserva") {
			total += 30;
		}{
			
		}
		return total;
	}
	
	@Override
	public String toString() {
		return "Tipo de jamon: " + c1.getRaza() + 
				"\n\tPeso: " + this.pesoEnKilos +
				"\n\tMeses de curación: " + this.mesesCuracion + " " + this.categoriaJamon() +
				"\n\tPrecio jamón: " + (this.precioKiLo() * this.pesoEnKilos);
	}
	
	
}
