package prPrac9;

public class Ejercicio04 {

	public static void main(String[] args) {
		
		String cadena = "Hola me llamo Cristian";
		
		//Averiguar la longitud de la cadena
		System.out.println("La longitud de la cadena es: " + cadena.length());
		
		//Mostrar el carácter que se encuentra en la posición 2 de mi cadena
		System.out.println("La posición 2 de mi cadena es: " + cadena.charAt(2));
		
		//Mostrar todas las vocales de mi cadena
		for (int i = 0; i < cadena.length(); i++) {
			if (cadena.charAt(i) == 'a' || cadena.charAt(i) == 'e' || cadena.charAt(i) == 'i'|| cadena.charAt(i) == 'o'
					|| cadena.charAt(i) == 'u') {
				System.out.print(cadena.charAt(i) + " ");
			}
		}
		//Borrar la penultima letra de una cadena
		StringBuffer cadenaNueva = new StringBuffer(cadena);
		
		System.out.println("\nEstoy en el stringbuilder");
		cadenaNueva.delete(cadenaNueva.length()-2, cadenaNueva.length()-1);
		System.out.println(cadenaNueva);
		
		//Meter en otro objeto de StringBuffer la misma cadena menos los 2 primeros caracteres
		//Esto hace que me crea una cadena igual pero empieza quitando los 2 primeros caracteres
		StringBuffer cadena2 = new StringBuffer(cadenaNueva.substring(2, cadenaNueva.length())); 
		System.out.println(cadena2);
		
		//Lo mismo que antes pero quitando los 2 últimos carácteres
		System.out.println("Quito los 2 primeros y últimos caracteres");
		StringBuffer cadena3 = new StringBuffer(cadena.substring(2, cadenaNueva.length()-1));
		System.out.println(cadena3);
		
		//Cambio las a minúsculas por A mayusculas
		for (int caracter = 0; caracter < cadena3.length(); caracter++) {
			if (cadena3.charAt(caracter) == 'a') {
				cadena3.replace(caracter, caracter+1, "A"); 
				//tengo que poner el +1 pq no es inclusivo al final, entonces pilla el rango
			}
		}
		System.out.println("Cambio las a por A");
		System.out.println(cadena3);
		
		//• Crea un array de caracteres cuyos elementos serán los de la cadena anterior.
		//Lo convierto en un toString de nuevo y lo paso a un array con el método toCharArray
		char [] arrayCaracteres = cadena3.toString().toCharArray(); 
		
		
		//Tengo que crear el objeto con los mismos valores en mayuscula
		cadena2 = new StringBuffer(cadena2.toString().toUpperCase());
		System.out.println("\nCadena 2 en mayuscula \n" + cadena2);
	}
	
}
