package prPracAñoPasado;

public class Vehiculo {

	private String matricula, modelo;
	private int numPlazas;
	private double precioAlquilerPorDia, consumoPorKM;
	
	public Vehiculo(String matricula, String modelo, int numPlazas, double precioAlquilerPorDia, double consumoPorKM) {
		super();
		this.matricula = matricula;
		this.modelo = modelo;
		this.numPlazas = numPlazas;
		this.precioAlquilerPorDia = precioAlquilerPorDia;
		this.consumoPorKM = consumoPorKM;
	}

	public String getMatricula() {
		return matricula;
	}

	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public double getPrecioAlquilerPorDia() {
		return precioAlquilerPorDia;
	}

	public void setPrecioAlquilerPorDia(double precioAlquilerPorDia) {
		this.precioAlquilerPorDia = precioAlquilerPorDia;
	}

	public double getConsumoPorKM() {
		return consumoPorKM;
	}

	public void setConsumoPorKM(double consumoPorKM) {
		this.consumoPorKM = consumoPorKM;
	}
	
	
	
	public int getNumPlazas() {
		return numPlazas;
	}

	public void setNumPlazas(int numPlazas) {
		this.numPlazas = numPlazas;
	}

	public double impuestos() {
		return 10 * numPlazas;
	}
	
	
	public double consumo100KM(double precioCombustiblePorKm) {
		return MetodosDeClase.costeCombustible(100, consumoPorKM, precioCombustiblePorKm);
	}
	
	@Override
	public String toString() {
		return getClass().getSimpleName().toUpperCase() +": " + this.matricula + " - " +
				this.modelo + 
				"\n\tImpuestos anuales: " + this.impuestos() + "€" +
				"\n\tPrecio alquiler diario: " + this.precioAlquilerPorDia +
				"\n\tNúmero de plazas: " + this.numPlazas ;
	}
	
	@Override
	public boolean equals(Object ob) {
		Vehiculo cta = (Vehiculo) ob;
		return (this.matricula.equals(cta.getMatricula()));
	}
}
