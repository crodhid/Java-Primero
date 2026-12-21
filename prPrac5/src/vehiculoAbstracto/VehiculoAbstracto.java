package vehiculoAbstracto;

import java.awt.Color;

public abstract class  VehiculoAbstracto {

	private Color color;
	private byte numRuedas;
	private short cilindrada, potencia;



	public VehiculoAbstracto(Color color) {
		super();
		this.color = color;
	}




	public VehiculoAbstracto(byte numRuedas) {
		super();
		this.numRuedas = numRuedas;
	}



	public VehiculoAbstracto(short cilindrada) {
		super();
		this.cilindrada = cilindrada;
	}


	public VehiculoAbstracto(Color color, byte numRuedas) {
		super();
		this.color = color;
		this.numRuedas = numRuedas;
	}

	
	
	
	public VehiculoAbstracto(Color color, byte numRuedas, short cilindrada) {
		super();
		this.color = color;
		this.numRuedas = numRuedas;
		this.cilindrada = cilindrada;
	}




	public VehiculoAbstracto(Color color, byte numRuedas, short cilindrada, short potencia) {
		super();
		this.color = color;
		this.numRuedas = numRuedas;
		this.cilindrada = cilindrada;
		this.potencia = potencia;
	}




	public Color getColor() {
		return color;
	}

	public void setColor(Color color) {
		this.color = color;
	}

	public byte getNumRuedas() {
		return numRuedas;
	}

	public void setNumRuedas(byte numRuedas) {
		this.numRuedas = numRuedas;
	}

	public short getCilindrada() {
		return cilindrada;
	}

	public void setCilindrada(short cilindrada) {
		this.cilindrada = cilindrada;
	}

	public short getPotencia() {
		return potencia;
	}

	public void setPotencia(short potencia) {
		this.potencia = potencia;
	}


	//metodo abstracto para calcular impuesto
	abstract float impuesto();




	@Override
	public String toString() {
		return "El vehículo de color: " + this.color +
				"\nNúmero de ruedas: " + this.numRuedas + 
				"\nCilindrada: " + this.cilindrada +
				"\nPotencia: " + this.potencia;
	}
	
	


}
