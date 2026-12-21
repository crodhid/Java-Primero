package vehiculoAbstracto;

import java.awt.Color;

public class Camion extends VehiculoAbstracto{

	private byte numEjes;
	public Camion(byte numRuedas) {
		super(numRuedas);
		// TODO Auto-generated constructor stub
	}
	public Camion(Color color, byte numRuedas) {
		super(color, numRuedas);
		// TODO Auto-generated constructor stub
	}
	public Camion(Color color, byte numRuedas, short cilindrada) {
		super(color, numRuedas, cilindrada);
		// TODO Auto-generated constructor stub
	}
	public Camion(Color color, byte numRuedas, short cilindrada, short potencia) {
		super(color, numRuedas, cilindrada, potencia);
		// TODO Auto-generated constructor stub
	}
	
	
	public Camion(Color color, byte numRuedas, short cilindrada, short potencia, byte numEjes) {
		super(color, numRuedas, cilindrada, potencia);
		this.numEjes = numEjes;
	}
	public byte getNumEjes() {
		return numEjes;
	}
	public void setNumEjes(byte numEjes) {
		this.numEjes = numEjes;
	}
	
	
	@Override
	float impuesto() {
		
		return ((super.getCilindrada() / 30) + (super.getPotencia()*20) + (super.getNumRuedas()*20) + (this.numEjes * 50));
	}
	
	
	@Override
	public String toString() {
		return super.toString() + "\nNúmero de ejes: " + this.numEjes+
									"\nImpuesto: " + impuesto();
	}
	
	
	

}
