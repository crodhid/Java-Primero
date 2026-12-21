package prPrac2;

public class Ejercicio51 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num, contador = 1;
		String cadena = "Encuentro ";
		
		do {
			
			num = (int) (Math.random()*100 + 1);
			
			if (num <= 50) {
				System.out.println(cadena +  contador + ": 1 ");
			}else if ((num> 50 && num < 80 )) {
				System.out.println(cadena + contador + ": X");
			}else {
				System.out.println(cadena + contador +": 2");
			}
			contador++;
			
		} while (contador <= 15);
	
		
		
		
		
	}

}
