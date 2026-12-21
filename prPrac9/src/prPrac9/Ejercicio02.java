package prPrac9;

public class Ejercicio02 {

	public static void main(String[] args) {
		//Genera un número entre 1 y 25
		System.out.println(Math.random()*25+1);
		
		//Raíz cúbica de 13 y 125
		System.out.println(Math.cbrt(13));
		System.out.println(Math.cbrt(125));
		//Este sirve para devolver un cociente pero no se bien que devuelve
		System.out.println(Math.IEEEremainder(125,13));
		
		
		//Prueba del metodo signum, saca 1 si es positivo y -1 si es negativo
		System.out.println(Math.signum(200));
		System.out.println(Math.signum(-200));
		System.out.println(Math.signum(-500));
		
		//Hipotenusa segun pitágoras
		System.out.println(Math.hypot(20, 40));
	}
	
}
