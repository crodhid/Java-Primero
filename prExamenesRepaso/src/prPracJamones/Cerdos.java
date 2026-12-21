package prPracJamones;

public class Cerdos {

	private String identificador;
	private Granja g1;
	private double pesoEnArrobas;
	private String raza;
	private char sexo;
	
	
	public Cerdos(String identificador, Granja g1, double pesoEnArrobas, char sexo) {
		super();
		this.identificador = identificador;
		this.g1 = g1;
		this.pesoEnArrobas = pesoEnArrobas;
		this.raza = "Blanca";
		this.sexo = sexo;
	}


	public String getIdentificador() {
		return identificador;
	}


	public void setIdentificador(String identificador) {
		this.identificador = identificador;
	}


	public Granja getG1() {
		return g1;
	}


	public void setG1(Granja g1) {
		this.g1 = g1;
	}


	public double getPesoEnArrobas() {
		return pesoEnArrobas;
	}


	public void setPesoEnArrobas(double pesoEnArrobas) {
		this.pesoEnArrobas = pesoEnArrobas;
	}


	public String getRaza() {
		return raza;
	}


	public void setRaza(String raza) {
		this.raza = raza;
	}


	public char getSexo() {
		return sexo;
	}


	public void setSexo(char sexo) {
		this.sexo = sexo;
	}
	
	
	
	


	public double calculaPrecio() {
		double precio = g1.getPrecioArrobaCarne(),total = 0;
		if (this.getSexo() == 'H') {
			precio += 2;
		}
		if (g1.isDenominacionOrigen() == true) {
			precio += 7;
		}
		
		return precio;
	}
	
	
	
	@Override
	public String toString() {
		return "Datos cerdo:" +
				"\n\tIdentificación: " + this.identificador +
				"\n\tProcedencia: " + g1.toString() +
				"\n\tPeso: " + this.pesoEnArrobas+ "@" + MetodosClase.arrobaKilos(this.pesoEnArrobas)+
				"\n\tPrecio por arroba: " + this.calculaPrecio() + "€"+
				"\n\tSexo: " + (this.sexo == 'M'?"Macho":"Hembra") +
				"\n\tRaza: " + this.raza ;
	}
}
