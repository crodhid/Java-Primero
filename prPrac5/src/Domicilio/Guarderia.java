package Domicilio;

public class Guarderia extends Colegio{

	private int superficie;

	public Guarderia(int numHabitaciones, int numPlantas, int areaTotal, Direccion dir, int numClases, int numOficinas,
			int superficie) {
		super(numHabitaciones, numPlantas, areaTotal, dir, numClases, numOficinas);
		this.superficie = superficie;
	}

	public int getSuperficie() {
		return superficie;
	}

	public void setSuperficie(int superficie) {
		this.superficie = superficie;
	}
	
	@Override
	public String toString() {
		return super.toString() + 
				"\nSuperficie para juegos: " + superficie +
				"\n IBI: 0€";
	}
	
}
