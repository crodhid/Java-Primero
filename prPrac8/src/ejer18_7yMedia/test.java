package ejer18_7yMedia;

public class test {

	public static void main(String[] args) {
		
		/**
		 * Prueba de la clase carta
		 */
		Carta c1 = new Carta(10, Palo.OROS);
		
		System.out.println(c1);
		System.out.println("Puntuación: " + c1.getPuntos7Media());
		
		Carta c2 = new Carta(7, Palo.COPAS);
		System.out.println(c2);
		System.out.println("Puntuación: " + c2.getPuntos7Media());
		
		Carta c3 = new Carta(10, Palo.OROS);
		if (c1.equals(c3)) {
			System.out.println("Son iguales");
		}else {
			System.out.println("Son distintas");
		}
		
		if (c1.equals(c2)) {
			System.out.println("Son iguales");
		}else {
			System.out.println("Son distintas");
		}
		
		Baraja b1 = new Baraja();
		System.out.println(b1);
		
		
		/**
		 * Recorrer el array de cartas con bucle foreach
		 */
		
		for (Carta elem : b1.getMiBaraja()) {
			System.out.println(elem);
		}
		
	}
	
	
}
