package prExamenA;

public class AsistenteVIP extends Asistente {

	/**
	 * Variables de instancia
	 */
	private String packRegalo;

	/**
	 * Constructor 
	 * @param dNI
	 * @param nombre
	 * @param fechaNacimiento
	 * @param fechaInscripcion
	 * @param packRegalo
	 */
	public AsistenteVIP(String dNI, String nombre, String fechaNacimiento, String fechaInscripcion, String packRegalo) {
		super(dNI, nombre, fechaNacimiento, fechaInscripcion);
		this.packRegalo = packRegalo;
	}
	


	/**
	 * Get y set
	 */
	public String getPackRegalo() {
		return packRegalo;
	}

	public void setPackRegalo(String packRegalo) {
		this.packRegalo = packRegalo;
	}


	/**
	 * Método que me permite calcular el precio de la inscripcion
	 */
	@Override
	double calculaPrecioInscripcion() {
		double resultado = 80;
		if (LibFechas8.getEdad(super.getFechaNacimiento()) < 18) {
			resultado = resultado *0.9;
		}
		return resultado;
	}

	@Override
	public String toString() {
		return super.toString() + 
				"\n\tPack de regalo: " + packRegalo;
	}


}
