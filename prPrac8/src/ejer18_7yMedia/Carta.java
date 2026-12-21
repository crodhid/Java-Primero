package ejer18_7yMedia;

import java.util.Objects;

public class Carta {

	/**
	 * Clase que guarda la informacion de un objeto tipo carta
	 * 		-Valor de carta del 1 al 10 (1 a 7, cartas del 1 al 7, 8 - sota, 9 - caballo , 10- rey)
	 * 		-Palo de la carta --> Oros, copas, bastos, espadas
	 */

	/**
	 * Variables de instancia
	 */
	private int num;
	private Palo palo;


	/**
	 * Constructor
	 * @param num
	 * @param palo
	 */
	public Carta(int num, Palo palo) {
		super();
		this.num = num;
		this.palo = palo;
	}


	public int getNum() {
		return num;
	}


	public void setNum(int num) {
		this.num = num;
	}


	public Palo getPalo() {
		return palo;
	}


	public void setPalo(Palo palo) {
		this.palo = palo;
	}


	
	/**
	 * Método que devuelve la puntuación de la carta
	 * @return
	 */
	public float getPuntos7Media() {
		return this.num<=7?this.num:0.5f;
	}
	@Override
	public String toString() {
		/*Switch hecho con yield*/
		String cad = switch(this.num) {
		case 1,2,3,4,5,6,7 -> {yield this.num + " de " + this.palo;}
		case 8 -> {yield "Sota de " + this.palo;}
		case 9 -> {yield "Caballo de " + this.palo;}
		case 10 -> {yield "Rey de " + this.palo;}
		default -> {yield "Carta no válida";}
		};
		return cad;
	}


	@Override
	public int hashCode() {
		return Objects.hash(num, palo);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Carta other = (Carta) obj;
		return num == other.num && palo == other.palo;
	}

	
	
	
	
}
