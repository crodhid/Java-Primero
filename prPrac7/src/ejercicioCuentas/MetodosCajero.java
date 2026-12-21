package ejercicioCuentas;

public interface MetodosCajero {

	public String disponible();
	public void sacar(Cuenta ob, int numSecreto, double cantidad);
	
}
