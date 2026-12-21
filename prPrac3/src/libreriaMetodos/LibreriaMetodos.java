package libreriaMetodos;

import java.io.ObjectInputFilter;

public class LibreriaMetodos {

	/**
	 * Método que dice si un número es primo o no
	 * @param n
	 * @return boolean
	 */
	public static boolean esPrimo(int n) {
		boolean total = false;
		int contador = 1, resultado = 0;
		while (n >= contador && resultado != 3) {

			if (n % contador == 0) {
				resultado++;
			}
			contador++;

		}

		if (resultado == 2) {
			total = true;
		}
		return total;
	}


	/**
	 * Método que calcula el factorial de un número dado
	 * @param n
	 * @return
	 */
	public static long factorial(long n) {
		int contador = (int) n ;
		long total = 1;

		if (n<0) {
			total = -1;
		}else {
			while (contador > 0) {
				total = total * contador;
				contador--;
			}
		}
		return total;

	}

	/**
	 * Método que calcula el combinatorio de dos números
	 * @param n1
	 * @param n2
	 * @return
	 */
	public static long combinatorio (long n1, long n2) {
		long resultado = 0;
		long n3 = n1 - n2;

		if ((n1<n2) || (n1<=0) || (n2 <= 0)) {
			resultado = -1;
		}else {
			resultado = factorial(n1) / (factorial(n2) * factorial(n3));
		}
		return resultado;
	}

	/**
	 * Método que calcula si un número es perfecto o no
	 * @param n
	 * @return
	 */
	public static boolean esPerfecto(int n) {
		int contador = 1, total = 0;
		boolean resultado = false;
		while (contador != n) {
			if (n % contador == 0) {
				total += contador;
			}
			contador++;
		}
		if (total == n) {
			resultado = true;
		}
		return resultado;
	}

	/**
	 * Método que calcula si dos números son amigos o no
	 * @param n1
	 * @param n2
	 * @return
	 */
	public static boolean sonAmigos(int n1, int n2) {
		int contadorn1 = 1, resultadon1 = 0, contadorn2 = 1, resultadon2 = 0;
		boolean estado = false;
		while (contadorn1 < n1) {
			if (n1 % contadorn1 == 0) {
				resultadon1 += contadorn1;
			}
			contadorn1++;
		}
		while (contadorn2 < n2) {
			if (n2 % contadorn2 == 0) {
				resultadon2 += contadorn2;
			}
			contadorn2++;
		}

		if (resultadon1 == n2 && resultadon2 == n1) {
			estado = true;
		}

		return estado;
	}

	/**
	 * Método para saber si dos números son primos entre sí
	 * @param n1
	 * @param n2
	 * @return
	 */
	public static boolean sonPrimos(int n1, int n2) {
		int contador = 1, aux, contadorTotal = 0;
		boolean estado = false;
		if (n2 > n1) {
			aux = n2;
			n2 = n1;
			n1 = aux;
		}
		while (contador != n1) {
			if (n1 % contador == 0 && n2 % contador == 0) {
				contadorTotal++;
			}
			contador++;
		}

		if (contadorTotal == 1) {
			estado = true;
		}
		return estado;
	}

	/**
	 * Metodo para saber el euler de un número
	 * @param n1
	 * @return
	 */
	public static int euler(int n1) {
		int contadorTotal = 0 , contador = 0;

		while (contador != n1) {
			if (sonPrimos(n1, contador)) {
				contadorTotal++;
			}
			contador++;
		}

		return contadorTotal;
	}

	/**
	 * Metodo para saber el maximo comun divisor de dos numeros
	 * @param n1
	 * @param n2
	 * @return
	 */
	public static int maxCD(int n1, int n2) {
		int contador = 1, aux, resultado = 0;
		if (n2 < n1) {
			aux = n2;
			n2 = n1;
			n1 = aux;
		}
		while (contador <= n1) {
			if (n1 % contador == 0 && n2 % contador == 0) {
				resultado = contador;
			}
			contador++;
		}
		return resultado;
	}

	/**
	 * Metodo que calcula fibonacci
	 * @param n
	 * @return
	 */
	public static int fibonacci(int n) {
	    int aux1, aux2, aux = 1, cont = 2;

	    if (n == 0) return 1;
	    if (n == 1) return 1;

	    aux1 = 1;
	    aux2 = 1;

	    while (cont <= n) {
	        aux = aux1 + aux2;
	        cont++;
	        aux1 = aux2;
	        aux2 = aux;
	    }

	    return aux;
	}



	/***
	 * Metodo que calcula el maximo comun divisor de forma recursiva 
	 * Caso base: a=b entonces el mcd = a o b
	 * si a > b = a - b
	 * si b > a = b-a
	 */


	public static int mcdRecursivo(int num1, int num2) {
		int resultado = 0 ;

		if (num1 > num2) {
			num1 = num1 - num2;
			return mcdRecursivo(num1 , num2);
		}
		if (num2 > num1) {
			num2 = num2 - num1;
			return mcdRecursivo(num1, num2);
		}

		if (num2 == num1) {
			resultado = num1;
		}

		return resultado;
	}

	/**
	 * Caso base: fib(1) = 1 y fib(0) = 1
	 * @param num1
	 * @return
	 */
	public static int fibRecur (int num1) {

		if (num1 == 0 || num1 == 1) {
			return 1;
		}
		return (fibRecur(num1 - 1) + fibRecur(num1 -2));

	}

	/**
	 * Caso base 2^1 = num1
	 * @param num1
	 */

	public static double potRecur(double num1, double exp) {
		if (exp == 0) {
			return 1;
		}

		if (exp > 0) {
			return num1 * potRecur(num1, exp-1);
		}else {
			return 1 / potRecur(num1, -exp);
		}

	}

	/**
	 * Método que calcula la suma hasta un número n de todos los fibonnaci anteriores a ese 
	 * número de forma recursiva
	 * @param num
	 * @return
	 */
	public static int sumFib(int num) {
		if (num == 0 || num == 1) {
			return 1;
		}
		return fibRecur(num) + sumFib(num-1);
	}
}
