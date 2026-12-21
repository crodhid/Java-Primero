package Domicilio;

public class Casa extends Edificio{

	private int numDormitorios, numBaños;
	

	public Casa(int numHabitaciones, int numPlantas, int areaTotal, Direccion dir, int numDormitorios, int numBaños) {
		super(numHabitaciones, numPlantas, areaTotal, dir);
		this.numDormitorios = numDormitorios;
		this.numBaños = numBaños;
	}


	public int getNumDormitorios() {
		return numDormitorios;
	}


	public void setNumDormitorios(int numDormitorios) {
		this.numDormitorios = numDormitorios;
	}


	public int getNumBaños() {
		return numBaños;
	}


	public void setNumBaños(int numBaños) {
		this.numBaños = numBaños;
	}
	
	
	public double calculaIBI() {
		return numBaños!=0 ?super.calculaIBI() +(10*numBaños) : super.calculaIBI();
		//Condicional para saber si tengo baños y sumarselo del tiron
	}
	
	
	@Override
	public String toString() {
		return super.toString() + 
				"\nNúmero de dormitorios: " + numDormitorios + 
				"\nNúmero de baños: " + numBaños;
	}
	
	

}
