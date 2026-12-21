package prEnumeraciones;

public enum Transporte2 {
	
	COCHE(60,4), CAMION(50,20), AVION(600,15), TREN(70,50), BARCO(20,0);
	
	/**
	 * Variable de instancia de cada constante
	 */
	private int velocidad; //velocidad t�pica de cada transporte
	private int numRuedas;
	
	/**
	 * Constructor, se ejecutar� por cada constante definida
	 * en la enumreaci�n
	 * @param s
	 */
	private Transporte2(int s, int ruedas){
		velocidad=s;
		numRuedas = ruedas;
		}
	
	/**
	 * M�todo que se ejecuta en funci�n de una de las constantes
	 * @return
	 */
	int getVelocidad(){return velocidad;}
	int getNumruedas() {return numRuedas;}
	
}






