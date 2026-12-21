package prPrac9;

import java.util.Random;

public class Ejercicio01 {

	public static void main(String[] args) {
		
		Random ob = new Random();
		
		System.out.println(ob.nextInt(100));
		
		//Me dice el nombre de la clase del objeto
		System.out.println(ob.getClass());
		
		//Me dice el nombre del paquete al que pertenece la clase del objeto
		System.out.println(ob.getClass().getPackageName());
		
	}
	
}
