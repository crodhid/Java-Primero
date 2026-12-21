package prExamenEstructuras;

public class Ejercicio01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int cont = 0, resultado = 0;
		boolean estado = false;
		while (estado != true) {
			cont++;
			if (resultado < 500) {
				resultado += 130;
				System.out.println("Minuto: " + cont  +": Se rellena rápido. Nivel = " + resultado);
			}else if (resultado > 500 && resultado < 800) {
				resultado += 50;
				System.out.println("Minuto: " + cont  +": Relleno lento. Nivel = " + resultado);
			}else if (resultado > 800) {
				resultado -= 10;
				System.out.println("Minuto: " + cont  +": Se vacía. Nivel = " + resultado);
			}else {
				estado = true;
			}
		}
		cont--;
		System.out.println("El depósito está estabilizado en " + resultado + " litros tras "+ cont + " minutos");
	}

}
