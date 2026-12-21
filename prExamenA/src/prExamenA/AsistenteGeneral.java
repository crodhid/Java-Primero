package prExamenA;

public class AsistenteGeneral extends Asistente {

	/**
	 * Variables de instancia
	 */
	private boolean accesoAnticipado;

	/**
	 * Constructor
	 * @param dNI
	 * @param nombre
	 * @param fechaNacimiento
	 * @param fechaInscripcion
	 * @param accesoAnticipado
	 */
	public AsistenteGeneral(String dNI, String nombre, String fechaNacimiento, String fechaInscripcion,
			boolean accesoAnticipado) {
		super(dNI, nombre, fechaNacimiento, fechaInscripcion);
		this.accesoAnticipado = accesoAnticipado;
	}

	/**
	 * Get y set
	 */
	public boolean isAccesoAnticipado() {
		return accesoAnticipado;
	}

	public void setAccesoAnticipado(boolean accesoAnticipado) {
		this.accesoAnticipado = accesoAnticipado;
	}

	@Override
	double calculaPrecioInscripcion() {
		double resultado = 50;
		if (LibFechas8.getEdad(super.getFechaNacimiento()) < 18) {
			resultado = resultado *0.9; 
		}
		
		if (accesoAnticipado) {
			resultado = resultado *0.8;
		}
		
		return resultado;
	}

	@Override
	public String toString(){
		return super.toString() +
				"\n\tVenta anticipada: " + (accesoAnticipado?"SI":"NO");
	}

}
