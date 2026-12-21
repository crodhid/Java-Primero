package prExamenA;

public class AsistenteExpositor extends Asistente{
	/**
	 * Variable de instancia
	 */
	private String nombreEmpresa;

	/**
	 * Constructor
	 * @param dNI
	 * @param nombre
	 * @param fechaNacimiento
	 * @param fechaInscripcion
	 * @param nombreEmpresa
	 */
	public AsistenteExpositor(String dNI, String nombre, String fechaNacimiento, String fechaInscripcion,
			String nombreEmpresa) {
		super(dNI, nombre, fechaNacimiento, fechaInscripcion);
		this.nombreEmpresa = nombreEmpresa;
	}

	/**
	 * Esta vez el método devuelve 0 ya que esta clase no debe pagar nada
	 */
	@Override
	double calculaPrecioInscripcion() {
		return 0;
	}
	
	@Override
	public String toString() {
		return super.toString() +
				"\n\tNombre empresa: " + nombreEmpresa;
	}
	
}
