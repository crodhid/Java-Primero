package ejer18_7yMedia;


/**
 * Clase baraja
 * La baraja la simularemos mediante un array de objetos de tipo carta,
 * en un principio la guardaremos las 40 cartas de forma ordenada
 * y despueés las mezclaremos (desordenar el array o mezclar)
 */
public class Baraja  {

	/**
	 * Variable de clase
	 */
	public static final int NUMCARTASBARAJA = 40;
	
	/**
	 * Variables de instancia
	 */
	
	private  Carta [] miBaraja; //Array con las 40 cartas
	private int posProximaCarta; //Indicará la posición en el array de la siguiente carta a sacar
	
	public Baraja() {
		//Variable local para usarla de contador para rellenar el array
		int contador = 0;
		
		this.posProximaCarta = 0; //Esto se puede omitir pq las variables de instancia numéricas por defecto ya está en cero
		this.miBaraja = new Carta[NUMCARTASBARAJA];
		
		//Creamos un array con los valores de la enumeración
		Palo [] arrayPalos = Palo.values();
		
		
		for(int contadorPalo = 0; contadorPalo < arrayPalos.length ; contadorPalo++) {//palos
			for(int contadorValor = 1; contadorValor <= 10; contadorValor++)  { //valor
				miBaraja[contador] = new Carta(contadorValor, arrayPalos[contadorPalo]);
				contador++;
			}
		}
		
		mezclar();
		
	}

	
	
	
	public Carta[] getMiBaraja() {
		return miBaraja;
	}




	public void setMiBaraja(Carta[] miBaraja) {
		this.miBaraja = miBaraja;
	}




	public int getPosProximaCarta() {
		return posProximaCarta;
	}




	public void setPosProximaCarta(int posProximaCarta) {
		this.posProximaCarta = posProximaCarta;
	}




	/*Método que se encarga de mezclar el array*/
	public void mezclar() {
		Carta cartaAux;
		int aux1, aux2;
		for(int cont = 1; cont <= 30; cont++) {
			aux1 = (int)(Math.random()*NUMCARTASBARAJA); //Genera un valor en
			aux2 = (int)(Math.random()*NUMCARTASBARAJA);
			cartaAux = miBaraja[aux1];
			miBaraja[aux1] = miBaraja[aux2];
			miBaraja[aux2] = cartaAux;
		}
	}
	
	/*Método que saca una carta de la baraja*/
	public Carta sacaCarta() {
		return this.miBaraja[this.posProximaCarta++]; //Aqui el ++ hace que primero coja el valor de la variable y una 
		//vez lo devuelve te suma un número a esa variable
	}
	
	/**
	 * Método que comprueba si nos quedan cartas en la baraja por sacar
	 * @return
	 */
	public boolean quedanCartas() {
		return posProximaCarta<NUMCARTASBARAJA;
	}
	
	@Override
	public String toString() {
		String cad = "Quedan " + (NUMCARTASBARAJA - this.posProximaCarta) + " cartas";
		
		for (int cont = this.posProximaCarta; cont < miBaraja.length; cont++) {
			cad += "\n " + this.miBaraja[cont];
		}
		return cad;
	}
	
	
	
}
