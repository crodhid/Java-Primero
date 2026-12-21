package prPracVinos;

public class Cosecha {

	private String descripcion, tipoRecogida, tipoUva;

	public Cosecha(String descripcion, String tipoRecogida, String tipoUva) {
		super();
		this.descripcion = descripcion;
		this.tipoRecogida = tipoRecogida;
		this.tipoUva = tipoUva;
	}

	public Cosecha(String descripcion, String tipoUva) {
		super();
		this.descripcion = descripcion;
		this.tipoUva = tipoUva;
		this.tipoRecogida = "Mecánica";
	}

	public Cosecha(String descripcion) {
		super();
		this.descripcion = descripcion;
		this.tipoUva = "Blanca";
		this.tipoRecogida = "Mecánica";
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getTipoRecogida() {
		return tipoRecogida;
	}

	public void setTipoRecogida(String tipoRecogida) {
		this.tipoRecogida = tipoRecogida;
	}

	public String getTipoUva() {
		return tipoUva;
	}

	public void setTipoUva(String tipoUva) {
		this.tipoUva = tipoUva;
	}
	
	@Override
	public String toString() {
		return getClass().getSimpleName().toUpperCase() + ": " +
				"\n\tDescripción: " + this.descripcion +
				"\n\tTipo de recogida:  " + this.tipoRecogida+
				"\n\tTipo de uva: " + this.tipoUva;
	}
	
	public String toStringLineal() {
		return this.descripcion + ", recogida de forma " + this.tipoRecogida + ", Uva " + this.tipoUva;
	}
}
