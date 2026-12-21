package Cuenta;

public class Cuenta {

	//Variable de clase
	public static final double INTERES = 0.03;
	
	
	//Variable de instancia
	private int numCuenta;
	private String nomTitular;
	private double saldo;
	private int contadorBanco = 0;
	
	
	public Cuenta(int numCuenta, String nomTitular, double saldo) {
		super();
		this.numCuenta = numCuenta;
		this.nomTitular = nomTitular;
		this.saldo = saldo;
		contadorBanco += this.saldo;
	}


	public int getNumCuenta() {
		return numCuenta;
	}


	public void setNumCuenta(int numCuenta) {
		this.numCuenta = numCuenta;
	}


	public String getNomTitular() {
		return nomTitular;
	}


	public void setNomTitular(String nomTitular) {
		this.nomTitular = nomTitular;
	}


	public double getSaldo() {
		return saldo;
	}


	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
	
	
	//Ingresa dinero
	public void ingreso(int cantidad) {
		this.saldo+= cantidad;
		contadorBanco += cantidad;
	}
		
	public void reintegro (int cantidad) {
		if (cantidad > this.saldo) {
			System.out.println("No hay dinero suficiente para poder sacarlo");
		}else {
			this.saldo-= cantidad;
		}
	}
	
	public void reseteaAcumuladorBanco() {
		this.contadorBanco = 0;
	}
	
	public double interesCuenta() {
		return this.saldo * INTERES;
	}
	
	@Override
	public boolean equals(Object ob) {
		Cuenta cta = (Cuenta) ob;
		return (this.numCuenta == cta.getNumCuenta() && 
				this.saldo == cta.saldo && 
				this.nomTitular.equals(cta.getNomTitular()));
	}
}
