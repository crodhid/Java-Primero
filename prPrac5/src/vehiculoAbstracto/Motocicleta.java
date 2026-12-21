package vehiculoAbstracto;

import java.awt.Color;

public class Motocicleta extends VehiculoAbstracto {

	private final static byte NUMRUEDAS = 2;
	
	private byte numPlazas;

	//Constructor de numruedas, sabe que es este porque es al unico que le llega un valor byte
	public Motocicleta() {
		super((byte)NUMRUEDAS);
	}

	public Motocicleta(byte numPlazas) {
		this();
		this.numPlazas = numPlazas;
	}
	
	public Motocicleta(Color color) {
		super(color);
	}
	
	public Motocicleta(Color color, short cilindrada) {
		super(color,NUMRUEDAS,cilindrada);
	}
	
	public Motocicleta(Color color, short cilindrada, short potencia) {
		super(color,NUMRUEDAS, cilindrada, potencia);
	}

	
	public byte getNumPlazas() {
		return numPlazas;
	}

	public void setNumPlazas(byte numPlazas) {
		this.numPlazas = numPlazas;
	}

	@Override
	float impuesto() {
		return ((super.getCilindrada() / 30) + (super.getPotencia() * 30));
	}
	
	@Override
	public String toString() {
		return super.toString() + "\nNúmero de ruedas: " + NUMRUEDAS +
				"\nNúmero de plazas: " + this.numPlazas +
				"\nImpuesto motocicleta: " + impuesto();
	}
	
	
}
