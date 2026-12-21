package ejercicioCuentas;

public class CuentaJoven extends Cuenta{

	private int edad;

	public CuentaJoven(String numCuenta, String nomTitular, int numSecreto, double saldoActual, int edad) {
		super(numCuenta, nomTitular, numSecreto, saldoActual);
		this.edad = edad;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}
	
	@Override
	public void reintegro(double cantidad) {
		if (super.getSaldoActual() < cantidad) {
			System.out.println("No puedes sacar esa cantidad de dinero no tienes tanto en la cuenta");
		}else {
			super.setSaldoActual(-cantidad);
		}
}

	@Override
	public String toString() {
		return super.toString() + "\nEdad: " + this.edad;
	}
	
}
