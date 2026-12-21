package prPracAñoPasado;

public class Furgoneta extends Vehiculo{
	
	private double volumenCargaMetrosCubicos;

	public Furgoneta(String matricula, String modelo, int numPlazas, double precioAlquilerPorDia, double consumoPorKM,
			double volumenCargaMetrosCubicos) {
		super(matricula, modelo, numPlazas, precioAlquilerPorDia, consumoPorKM);
		this.volumenCargaMetrosCubicos = volumenCargaMetrosCubicos;
	}

	
	public double getVolumenCargaMetrosCubicos() {
		return volumenCargaMetrosCubicos;
	}

	public void setVolumenCargaMetrosCubicos(double volumenCargaMetrosCubicos) {
		this.volumenCargaMetrosCubicos = volumenCargaMetrosCubicos;
	}
	
	@Override
	public double impuestos(){
		double total = super.impuestos();
		if (volumenCargaMetrosCubicos > 5) {
			total += 100;
		}else {
			total += 50;
		}
		return total;
	}
	
	
	@Override
	public String toString() {
		return super.toString() + "\n\tVolumen de carga: " + this.volumenCargaMetrosCubicos + " mt. cúbicos";
	}
	
}
