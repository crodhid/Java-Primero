package Domicilio;

public class Colegio extends Edificio{
	
	private int numClases, numOficinas;

	

	public Colegio(int numHabitaciones, int numPlantas, int areaTotal, Direccion dir, int numClases, int numOficinas) {
		super(numHabitaciones, numPlantas, areaTotal, dir);
		this.numClases = numClases;
		this.numOficinas = numOficinas;
	}

	public int getNumClases() {
		return numClases;
	}

	public void setNumClases(int numClases) {
		this.numClases = numClases;
	}

	public int getNumOficinas() {
		return numOficinas;
	}

	public void setNumOficinas(int numOficinas) {
		this.numOficinas = numOficinas;
	}
	
	public double calculaIBI() {
		return super.calculaIBI()-500;
	}
	
	
	@Override
	public String toString() {
		return super.toString() + 
				"\nNúmero de clases: " + numClases +
				"\nNúmero de oficinas"+ numOficinas;
	}
	
	
}
