package prPracAñoPasado;

public class Turismos extends Vehiculo{

	private String clasificacion;
	private boolean electrico;
	public Turismos(String matricula, String modelo, int numPlazas, double precioAlquilerPorDia, double consumoPorKM,
			String clasificacion, boolean electrico) {
		super(matricula, modelo, numPlazas, precioAlquilerPorDia, consumoPorKM);
		this.clasificacion = clasificacion.toUpperCase();
		this.electrico = electrico;
	}
	public String getClasificacion() {
		return clasificacion;
	}
	public void setClasificacion(String clasificacion) {
		this.clasificacion = clasificacion;
	}
	public boolean isElectrico() {
		return electrico;
	}
	public void setElectrico(boolean electrico) {
		this.electrico = electrico;
	}
	
	 @Override
	 public double impuestos() {
		 double total = super.impuestos();
		 if (electrico) {
			total-=20;
		}else {
			total+=50;
		}
		 
		 if (clasificacion == "SUV") {
			total += 25;
		}
		 
		 return total;
	 }
	 
	 
	 @Override
	 public String toString() {
		 return super.toString() + "\n\t" + (this.electrico?"Electrico":"") + " - Tipo: " + this.clasificacion; 
	 }
}
