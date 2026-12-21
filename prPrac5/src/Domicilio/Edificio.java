package Domicilio;

public class Edificio {

	private int numHabitaciones, numPlantas, areaTotal;
	private Direccion dir;
	
	
	public Edificio(int numHabitaciones, int numPlantas, int areaTotal, Direccion dir) {
		super();
		this.numHabitaciones = numHabitaciones;
		this.numPlantas = numPlantas;
		this.areaTotal = areaTotal;
		this.dir = dir;
	}


	public int getNumHabitaciones() {
		return numHabitaciones;
	}


	public void setNumHabitaciones(int numHabitaciones) {
		this.numHabitaciones = numHabitaciones;
	}


	public int getNumPlantas() {
		return numPlantas;
	}


	public void setNumPlantas(int numPlantas) {
		this.numPlantas = numPlantas;
	}


	public int getAreaTotal() {
		return areaTotal;
	}


	public void setAreaTotal(int areaTotal) {
		this.areaTotal = areaTotal;
	}

	
	
	public Direccion getDom() {
		return dir;
	}


	public void setDom(Direccion dom) {
		this.dir = dom;
	}


	public double calculaIBI() {
		return (double)(areaTotal * 1.2)+ (numPlantas * 100);
	}
	
	@Override
	public String toString() {
		return "El " + getClass().getSimpleName().toUpperCase()+ dir.toString() +
				"\nNúmero de habitaciones: " + numHabitaciones +
				"\nNúmero de plantas: " + numPlantas +
				"\nÁrea total: " + areaTotal +
				"\nIBI: " + this.calculaIBI();
	}
	
	
	
	
}
