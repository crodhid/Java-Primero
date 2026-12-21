package prPracAñoPasado;


public class Cliente {

	/**
	 * Variables de instancia
	 */
	private String nombre, dni, numTelefono;
	private boolean vip;
	
	/**
	 * Primer constructor con todos lso parametros
	 * @param nombre
	 * @param dni
	 * @param numTelefono
	 */
	public Cliente(String nombre, String dni, String numTelefono) {
		super();
		this.nombre = nombre;
		this.dni = dni;
		this.numTelefono = numTelefono;
		this.vip = false;
	}

	/**
	 * Segundo constructor con 2 de los parametros
	 * @param nombre
	 * @param dni
	 */
	public Cliente(String nombre, String dni) {
		super();
		this.nombre = nombre;
		this.dni = dni;
		this.vip = false;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public String getNumTelefono() {
		return numTelefono;
	}

	public void setNumTelefono(String numTelefono) {
		this.numTelefono = numTelefono;
	}

	public boolean isVip() {
		return vip;
	}

	public void setVip(boolean vip) {
		this.vip = vip;
	}
	
	
	@Override
	public String toString() {
		return getClass().getSimpleName() + ": " + this.nombre + 
				" (DNI: " + this.dni + ", Tlf.: " + (this.numTelefono == null?"No disponible": this.numTelefono) +
				" - " + (this.vip?"VIP":"No VIP");
	}
	
	@Override
	public boolean equals(Object ob) {
		Cliente cta = (Cliente) ob;
		return (this.dni.equals(cta.getDni()));
	}

	
	
	
}
