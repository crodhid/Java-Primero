package prExamenObjetos;

public class Organizador {

	private String cif, nombre;
	private boolean VIP;
	
	public Organizador() {
		super();
		this.VIP = false;
	}

	public Organizador(String cif, String nombre, boolean vIP) {
		super();
		this.cif = cif;
		this.nombre = nombre;
		VIP = vIP;
	}

	public String getCif() {
		return cif;
	}

	public void setCif(String cif) {
		this.cif = cif;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public boolean isVIP() {
		return VIP;
	}

	public void setVIP(boolean vIP) {
		VIP = vIP;
	}
	
	@Override
	public String toString() {
		return this.cif + " - " + this.nombre +  (this.VIP?" (Sí aplica descuentos VIP)":" (No aplica descuentos VIP)");
	}
	
}
