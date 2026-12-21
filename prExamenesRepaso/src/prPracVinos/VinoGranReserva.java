package prPracVinos;

public class VinoGranReserva extends VinoReserva{

	private String tipoTonel, capacidadBarril;

	public VinoGranReserva(String nombre, String tipo, Cosecha c1, Enólogo e1, int maduracion, int graduacion,
			String denominacionOrigen, String tipo2, String capacidad) {
		super(nombre, tipo, c1, e1, maduracion, graduacion, denominacionOrigen);
		tipoTonel = tipo2;
		capacidadBarril = capacidad;
	}

	public String getTipoTonel() {
		return tipoTonel;
	}

	public void setTipoTonel(String tipoTonel) {
		this.tipoTonel = tipoTonel;
	}
	
	
	public String getCapacidadBarril() {
		return capacidadBarril;
	}

	public void setCapacidadBarril(String capacidadBarril) {
		this.capacidadBarril = capacidadBarril;
	}

	@Override
	public double precioBruto(){
		double total = super.precioBruto();
		if (this.tipoTonel.equalsIgnoreCase("barril")) {
			total += 4;
		}
		
		return total;
	}
	
	@Override
	public String toString() {
		return super.toString() + "\n\tTipo de vasija o tonel: " + this.tipoTonel + 
				"\n\tCon capacidad para: " +this.capacidadBarril + " litros";
	}
	
}
