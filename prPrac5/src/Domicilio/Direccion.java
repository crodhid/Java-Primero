package Domicilio;

public class Direccion {

	private String nomCalle, codPostal;
	private int numDomicilio;
	
	
	public Direccion(String nomCalle, String codPostal, int numDomicilio) {
		super();
		this.nomCalle = nomCalle;
		this.codPostal = codPostal;
		this.numDomicilio = numDomicilio;
	}


	public String getNomCalle() {
		return nomCalle;
	}


	public void setNomCalle(String nomCalle) {
		this.nomCalle = nomCalle;
	}


	public String getCodPostal() {
		return codPostal;
	}


	public void setCodPostal(String codPostal) {
		this.codPostal = codPostal;
	}


	public int getNumDomicilio() {
		return numDomicilio;
	}


	public void setNumDomicilio(int numDomicilio) {
		this.numDomicilio = numDomicilio;
	}


	@Override
	public String toString() {
		return " en la calle: " + nomCalle + 
				"\nCon número: " + numDomicilio +
				"\nCódigo postal: " + codPostal;
	}
	
	
	
	
}
