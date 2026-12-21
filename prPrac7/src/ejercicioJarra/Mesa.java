package ejercicioJarra;

public class Mesa {

	private Jarra j1, j2;

	/**
	 * Método al que le llegan las dos jarras creadas ya
	 * @param j1
	 * @param j2
	 */
	public Mesa(Jarra j1, Jarra j2) {

		if (j1.equals(j2)) {
			throw new RuntimeException();
		}else {
			this.j1 = j1;
			this.j2 = j2;
		}
	}

	/**
	 * Método al que le llegan las capacidades de las 2 jarras
	 * @param capacidad1
	 * @param capacidad2
	 */
	public Mesa(int capacidad1, int capacidad2) {
		j1.setCapacidad(capacidad1);
		j1.setContenido(0);

		j2.setCapacidad(capacidad2);
		j2.setContenido(0);
	}

	public void capacidad (int numJarra) {
		if (numJarra == 1) {
			System.out.println("La primera jarra tiene de capacidad: " + j1.getCapacidad());
		}else if (numJarra == 2) {
			System.out.println("La segunda jarra tiene de capacidad: " + j2.getCapacidad());
		}else {
			System.out.println("Número introducido incorrecto");
		}
	}

	public void contenido(int numJarra) {
		if (numJarra == 1) {
			System.out.println("La primera jarra tiene de contenido: " + j1.getContenido());
		}else if (numJarra == 2) {
			System.out.println("La segunda jarra tiene de contenido: " + j2.getContenido());
		}else {
			System.out.println("Número introducido incorrecto");
		}
	}

	public void llenaJarra(int numJarra) {
		if (numJarra == 1) {
			j1.setContenido(j1.getCapacidad());
		}else if (numJarra == 2) {
			j2.setContenido(j2.getCapacidad());
		}else {
			System.out.println("Número introducido incorrecto");
		}
	}

	/**
	 * Método que llena la jarra especificada y controla si ya esta llena o no
	 * @param numJarra
	 * @param cantidad
	 */
	public void llenaJarraCantidad(int numJarra, int cantidad) {
		if (numJarra == 1) {
			if ((j1.getContenido() + cantidad) > j1.getCapacidad()) {
				j1.setContenido(j1.getCapacidad());
			}else {
				j1.setContenido(j1.getContenido() + cantidad);
			}	
		}else if (numJarra == 2) {
			if ((j2.getContenido() + cantidad) > j2.getCapacidad()) {
				j2.setContenido(j2.getCapacidad());
			}else {
				j2.setContenido(j2.getContenido() + cantidad);
			}
		}else {
			System.out.println("Número introducido incorrecto");
		}
	}
	
	public void vaciaJarra(int numJarra) {
		if (numJarra == 1) {
			j1.setContenido(0);
		}else if (numJarra == 2) {
			j2.setContenido(0);
		}else {
			System.out.println("Número introducido incorrecto");
		}
	}

	public void llenaDesdeOtraJarra(int numJarraEmisora) {
		if (numJarraEmisora == 1) {
			if (j2.getContenido() == j2.getCapacidad()) {
				System.out.println("No se puede llenar más la jarra esta llena");
			}else if (j1.getContenido() == 0) {
				System.out.println("No se puede llenar ya que la otra jarra no contiene agua");
			}else {
				while (j2.getCapacidad() > j2.getContenido() && j1.getContenido() > 0) {
					j2.setContenido(j2.getContenido() + 1);
					j1.setContenido(j1.getContenido() -1);
				}
			}
		}else if (numJarraEmisora == 2) {
			if (j1.getContenido() == j1.getCapacidad()) {
				System.out.println("No se puede llenar más la jarra esta llena");
			}else if (j2.getContenido() == 0) {
				System.out.println("No se puede llenar ya que la otra jarra no contiene agua");
			}else {
				while (j1.getCapacidad() > j1.getContenido() && j2.getContenido() > 0) {
					j1.setContenido(j1.getContenido() + 1);
					j2.setContenido(j2.getContenido() -1);
				}
			}
		}else {
			System.out.println("Numero incorrecto");
		}
	}
	
	
	@Override
	public String toString(){
		return "M(" + j1.toString() + ", " + j2.toString() + ")";
	}
	
}
