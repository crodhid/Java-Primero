package prPrueba;

public class randomDecimales {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		double num;
		
		num = Math.random()*100+1;
		System.out.println(num);
		
		/*generar un número aleatorio entre 1 y 30 con decimales*/
		num = Math.random()*30 + 1;
		System.out.println(num);
		
		/*Generar un numero aleatorio entre 20 y 40*/
		
		int num2;
		num2 = (int) (Math.random()*30 +50);
		System.out.println(num2);
	}
}
