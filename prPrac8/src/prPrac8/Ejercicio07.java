package prPrac8;

public class Ejercicio07 {

	public static void main(String[] args) {
		int  [] ejercicio7 = new int [50];
		int num = 0; 

		for (int i = 0; i < ejercicio7.length; i++) {
			do {
				num = (int) (Math.random()*50+1);

			} while (existeNum(ejercicio7, num) == false);
			ejercicio7[i] = num;

			System.out.println(ejercicio7[i]);
		}
	}

	public static boolean existeNum(int [] array, int num) {
		boolean estado = true;
		int contador = 0;

		while (contador < array.length && estado == true) {
			if (array[contador] == num) {
				estado = false;
			}
			contador++;
		}


		return estado;
	}
}
