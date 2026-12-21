package ejercicioCuentas;

public class CuentaEmpresarial extends Cuenta{

	private String nomEmpresa, fechaCreacion;
	private double sumIngresos, sumReintegros;
	
	public CuentaEmpresarial(String numCuenta, String nomTitular, int numSecreto, double saldoActual, String nomEmpresa,
			String fechaCreacion) {
		super(numCuenta, nomTitular, numSecreto, saldoActual);
		this.nomEmpresa = nomEmpresa;
		this.fechaCreacion = fechaCreacion;
		this.sumIngresos = 0;
		this.sumReintegros = 0;
	}

	public String getNomEmpresa() {
		return nomEmpresa;
	}

	public void setNomEmpresa(String nomEmpresa) {
		this.nomEmpresa = nomEmpresa;
	}

	public String getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(String fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public double getSumIngresos() {
		return sumIngresos;
	}

	public void setSumIngresos(double sumIngresos) {
		this.sumIngresos = sumIngresos;
	}

	public double getSumReintegros() {
		return sumReintegros;
	}

	public void setSumReintegros(double sumReintegros) {
		this.sumReintegros = sumReintegros;
	}

	@Override
	public void imposicion(double cantidad) {
		this.setSaldoActual(this.getSaldoActual() + cantidad);
		this.sumIngresos += cantidad;
	}
	
	@Override
	public void reintegro(double cantidad) {
		this.setSaldoActual(this.getSaldoActual() - cantidad);
		this.sumReintegros += cantidad;
	}
	
	public void resetSumIngresos(String fecha) {
		this.sumIngresos = 0;
		System.out.println("La suma de los ingresos se ha puesto a 0 el " + fecha);
	}
	
	public void resetSumReintegros(String fecha) {
		this.sumReintegros = 0;
		System.out.println("La suma de los reintegros se ha puesto a 0 el " + fecha);
	}
	
	@Override
	public String toString() {
		return super.toString() + "\nNombre de la empresa: " + this.nomEmpresa +
				"\nSuma de todos los ingresos: " + this.sumIngresos +
				"\nSuma de todos los reintegros: " + this.sumReintegros +
				"\nFecha de creación de la cuenta: " + this.fechaCreacion;
	}
	
}
