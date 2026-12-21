package ejercicioJarra;

public class Jarra {

	private int capacidad, contenido;

	public Jarra(int capacidad) {
		super();
		if (capacidad <= 0) {
			throw new RuntimeException();
		}else {
			this.capacidad = capacidad;
			this.contenido = 0;
		}


	}

	public Jarra() {
		this.capacidad = 2;
		this.contenido = 0;
	}

	public int getCapacidad() {
		return capacidad;
	}


	public void setCapacidad(int capacidad) {
		this.capacidad = capacidad;
	}

	public int getContenido() {
		return contenido;
	}

	public void setContenido(int contenido) {
		this.contenido = contenido;
	}

	public void llenaJarra() {
		this.setContenido(capacidad);
	}

	public void llenaCantidadJarra(int cantidad) {
		if ((contenido += cantidad) > capacidad) {
			System.out.println("No puedes llenarla por encima de la capacidad total");
		}else {
			contenido += cantidad;
		}

	}

	public void llenaCantidadJarraOtraJarra(Jarra ob) {

		if (this.contenido == capacidad) {
			System.out.println("No se puede llenar más la jarra esta llena");
		}else if (ob.getContenido() == 0) {
			System.out.println("No se puede llenar ya que la otra jarra no contiene agua");
		}else {
			while (capacidad > contenido && ob.getContenido() > 0) {
				this.contenido++;
				ob.setContenido(ob.getContenido() -1);
			}
		}
	}

	public void vaciaJarra() {
		this.contenido = 0;
	}

	public boolean estaLlena() {
		return this.contenido == capacidad;
	}

	public boolean estaVacia() {
		return this.contenido == 0;
	}


	@Override
	public String toString() {
		return "J(" + this.capacidad + "," + this.contenido +")";
	}

}
