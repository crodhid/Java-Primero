package prPracVinos;

public class VinoReserva extends Vinos {

	private String denominacionOrigen;

	public VinoReserva(String nombre, String tipo, Cosecha c1, Enólogo e1, int maduracion, int graduacion,
			String denominacionOrigen) {
		super(nombre, tipo, c1, e1, maduracion, graduacion);
		this.denominacionOrigen = denominacionOrigen;
	}
	
	@Override
	public String toString() {
		return super.toString() + "\n\tDenominación de origen: " + this.denominacionOrigen;
	}
	
}
