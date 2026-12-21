package juego7Media_Ejer16;

import java.util.Arrays;
import java.util.Random;

/**
 * Clase Juego7Media, en esta clase la baraja la simulamos con una matriz 4x10, donde en 
 * cada fila tendremos las 10 (1,2,3,4,5,6,7, sota, caballo y rey) cartas de cada palo 
 * (oros, copas, bastos y espadas) 
 * 
 *  
 * Este plantemiento evidencia claramente, que necesitaríamos otra clase
 * que sería la clase Carta, ya que estamos mezclado los métodos que trabajan
 * con la baraja (sacaCarta, toString, ...) con métodos de una carta en concreto
 * (puntuacionCarta, toStringCarta, ...)
 * 
 * En futuras revisiones de este ejericio, se deberemos añadir la clase Carta
 * 
 * @author profesor
 */

public class Juego7Media {

	/**
	 * Variables de clase
	 */
	private static Random aleatorio;

	/**
	 * Variables de instancia
	 */
	private boolean [][] baraja;  // Matriz que representa la baraja
	private int cartasRestantes;  // Cartas que me quedan por sacar


	/**
	 * Inicializador estático
	 */
	static {
		aleatorio = new Random();
	}


	/**
	 * Constructor
	 */
	public Juego7Media() {
		/*Relleno el array esta es mi forma*/ 
		//		for (int filas = 0; filas < baraja.length; filas++) {
		//			for (int columnas = 0; columnas < baraja[filas].length; columnas++) {
		//				baraja[filas][columnas] = true;
		//				cartasRestantes++;
		//			}
		//		}
		this.baraja = new boolean [4][10];
		this.cartasRestantes = 40;
		//Relleno el array con la clase arrays
		for (int fila = 0; fila < baraja.length; fila++) {
			Arrays.fill(this.baraja[fila], true);
		}
	}

	/**
	 * Métodos get y set
	 */
	public boolean[][] getBaraja() {return baraja;}

	public int getCartasRestantes() {return cartasRestantes;}

	public void setBaraja(boolean[][] baraja) {
		this.baraja = baraja;
	}

	public void setCartasRestantes(int cartasRestantes) {
		this.cartasRestantes = cartasRestantes;
	}

	public static Random getAleatorio() {return aleatorio;}


	/**
	 * M todo que comprueba si me quedan cartas en la baraja
	 * @return
	 */
	public boolean quedanCartas() {
		return cartasRestantes>0;
	}

	/**
	 * Método que permite sacar una carta de la baraja
	 * @return --> un array con 2 elementos con la fila y la columna
	 *         --> un null si no hay cartas
	 */
	public int[] sacaCarta() {
		//Mi forma
		//		int [] resultado = new int [2];
		//		resultado[0] = aleatorio.nextInt(baraja.length)-1;
		//		resultado[1] = aleatorio.nextInt(baraja[0].length)-1;
		//		if(baraja [resultado[0]] [resultado[1]] != false){
		//			this.baraja [resultado[0]] [resultado[1]] = false;
		//			return resultado;
		//		}else{
		//			return null;
		//		}

		//forma clase
		if (!quedanCartas()) {
			return null;
		}

		int [] resultado = new int [2];

		do {
			resultado[0] = aleatorio.nextInt(baraja.length) ; //genera numeros entre 0 y 3 ya q length es 4
			resultado[1] = aleatorio.nextInt(baraja[0].length) ; // genera numeros entre 0 y 9 ya que columnas son 10
			
		} while (baraja [resultado[0]] [resultado[1]] == false);

		baraja [resultado[0]] [resultado[1]] = false;
		cartasRestantes--;
		return resultado;
	}


	/**
	 * M todo que devuelve la puntuaci n de una carta en el juego de la 7 y media
	 * @return --> 1..7 si la carta tiene un valor de 1 a 7
	 *         --> 0,5  si es sota, caballo o rey
	 */
	public float getPuntuacionCarta(int col) {

		if (col < 7) {
			return col +1;
		}else {
			return 0.5f;
		}
	}

	/**
	 * Método que devuelve una representació tipo String de una carta
	 * @param palo --> Valor de 0 a 3
	 * @param valor --> Valor de 0 a 9
	 * @return --> Por ejemplo: 3 de oros, Sota de copas, Rey de bastos, ...
	 */
	public String toStringCarta1(int palo, int valor) {
		String resultado = "";
			switch(valor) {
			case 0: 
			case 1:  
			case 2:
			case 3:  
			case 4: 
			case 5: 
			case 6: resultado+= (valor+1) + " de"; break; //me ahorro escribirlo todo
			case 7: resultado += "Sota de "; break;
			case 8: resultado += "Caballo de "; break;
			case 9: resultado += "Rey de "; break;
			}

			switch(palo) {
			case 0: resultado += "oros"; break;
			case 1: resultado += "copas"; break;
			case 2: resultado += "bastos"; break;
			case 3: resultado += "espadas"; break;
			}
		
		return resultado;
	}

	


	/**
	 * Redefinición de toString, muestra las cartas restantes
	 */
	@Override
	public String toString() {
		String cad = "\nEn la baraja quedan: " + this.cartasRestantes + " cartas";
		
		for (int fila = 0; fila < baraja.length; fila++) {
			for (int columna = 0; columna < baraja[fila].length; columna++) {
				cad += "\n\t" + toStringCarta1(fila, columna);
			}
		}
		
		return cad;
	}

}







