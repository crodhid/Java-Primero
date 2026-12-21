package prEjemplosColecciones;

import java.util.Objects;

public class Cuenta {

	private String numCuenta, nomTitular;
	private int numSecreto;
	private double saldoActual;
	public Cuenta(String numCuenta, String nomTitular, int numSecreto, double saldoActual) {
		super();
		this.numCuenta = numCuenta;
		this.nomTitular = nomTitular;
		this.numSecreto = numSecreto;
		this.saldoActual = saldoActual;
	}
	public String getNumCuenta() {
		return numCuenta;
	}
	public void setNumCuenta(String numCuenta) {
		this.numCuenta = numCuenta;
	}
	public String getNomTitular() {
		return nomTitular;
	}
	public void setNomTitular(String nomTitular) {
		this.nomTitular = nomTitular;
	}
	public int getNumSecreto() {
		return numSecreto;
	}
	public void setNumSecreto(int numSecreto) {
		this.numSecreto = numSecreto;
	}
	public double getSaldoActual() {
		return saldoActual;
	}
	public void setSaldoActual(double saldoActual) {
		this.saldoActual = saldoActual;
	}
	
		
	public void imposicion(double cantidad) {
		this.saldoActual += cantidad;
	}
	
	public void reintegro(double cantidad) {
			this.saldoActual -= cantidad;
	}
	
	public boolean validar(int codigo) {
		return (numSecreto == codigo?true:false);
	}
	
	@Override
	public String toString() {
		return "\nLa cuenta de: " + this.nomTitular +
				"\nSu número es: " + this.numCuenta + 
				"\nTiene un saldo de: " + this.saldoActual;
	}
	@Override
	public int hashCode() {
		return Objects.hash(numCuenta);
	}
	@Override
	public boolean equals(Object obj) {
		Cuenta cta = (Cuenta) obj;
		return Objects.equals(numCuenta, cta.numCuenta);
	}
	
	
	
}
