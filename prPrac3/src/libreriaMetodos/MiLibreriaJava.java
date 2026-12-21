package libreriaMetodos;

import java.util.InputMismatchException;
import java.util.Iterator;
import java.util.Scanner;

public class MiLibreriaJava {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num1 = 0;

		try (Scanner sc = new Scanner(System.in)){
			try {
				while (num1 != 17) {
					menu();
					num1 = sc.nextInt();

					switch (num1) {
					case 1 -> procesoPrimo(sc);
					case 2 ->procesoFactorial(sc);
					case 3 -> procesoCombinatorio(sc);
					case 4 ->procesoEsPerfecto(sc);
					case 5 ->procesoSonAmigos(sc);
					case 6->procesoSonPrimos(sc);
					case 7 -> procesoEuler(sc);
					case 8 -> procesoMaxCD(sc);
					case 9 -> procesoMcdRecursivo(sc);
					case 10 -> procesoFibonacci(sc);
					case 11 -> procesoFibRecur(sc);
					case 12 -> procesoPotRecur(sc);
					case 13 -> procesoSumFib(sc);
					case 14 -> procesoCuentaPrimos(sc);
					case 15 -> procesoCuentaPerfectos(sc);
					case 16 -> procesoCuentaAmigos(sc);
					case 17 -> System.out.println("Programa finalizado");
					default -> System.out.println("Opción erronea");
					}
				}
			} catch (InputMismatchException e) {
				sc.nextLine();
				System.out.println("Debe teclear un valor numérico");
			}
		}
	}

	public static void menu() {
		System.out.println("1. para saber si el número es primo o no."
				+ "\n2. Para saber el factorial de un número."
				+ "\n3. Para calcular el combinatorio de dos números."
				+ "\n4. Para saber si un número es perfecto o no."
				+ "\n5. Para saber si dos números son amigos."
				+ "\n6. Para saber si dos números son primos entre si."
				+ "\n7. Para calcular la funcion de euler de un número."
				+ "\n8. Para calcular el MCD de dos números de forma iterativa."
				+ "\n9. Para calcular el MCD de dos números de forma recursiva."
				+ "\n10. Para calcular la serie fibonacci de forma iterativa."
				+ "\n11. Para calcular la seria fibonacci de forma recursiva."
				+ "\n12. Para calcular la potencia de forma recursiva."
				+ "\n13. Para calcular la suma de la serie de fibonnaci de forma recursiva."
				+ "\n14. Para calcular cuantos números son primos entre dos números dados"
				+ "\n15. Para calcular cuales números son perfectos entre dos números dados"
				+ "\n16. Proceso que dice cuales son amigos entre dos números dados."
				+ "\n17. Salir del programa."
				+ "\n\t\tIntroduce el número.");
	}

	/**
	 * Método para saber si un número es primo o no
	 * @param sc
	 */
	public static void procesoPrimo(Scanner sc) {
		int n;
		System.out.println("Dime el número del cual quieres saber si es primo o no");
		n = sc.nextInt();

		System.out.println(LibreriaMetodos.esPrimo(n)?"El número es primo": "El número no es primo"); 
	}

	/**
	 * Método que calcula el factorial de un número
	 * @param n
	 */
	public static void procesoFactorial(Scanner sc) {
		long n ;
		System.out.println("Dime el número y le calculo el factorial");
		n = sc.nextLong();
		System.out.println(LibreriaMetodos.factorial(n)); 
	}


	/**
	 * Método que calcula el combinatorio de dos números
	 * @param n1
	 * @param n2
	 */
	public static void procesoCombinatorio (Scanner sc) {
		long n1, n2, total = 0;
		System.out.println("Dime los dos números y te hago su combinatorio: ");
		n1 = sc.nextLong();
		n2 = sc.nextLong();

		total = LibreriaMetodos.combinatorio(n1, n2);

		System.out.println(LibreriaMetodos.combinatorio(n1, n2)==-1?"El primer número es menor o alguno de los dos números es 0": total); 
	}

	/**
	 * Método que calcula si un número es perfecto o no
	 * @param n
	 */
	public static void procesoEsPerfecto(Scanner sc) {
		int n1;
		System.out.println("Dime el número y te digo si es perfecto o no");
		n1 = sc.nextInt();
		System.out.println(LibreriaMetodos.esPerfecto(n1)?"El número es perfecto":"El número no es perfecto"); 
	}


	/**
	 * Método que calcula si dos números son amigos o no
	 * @param n1
	 * @param n2
	 */
	public static void procesoSonAmigos(Scanner sc) {
		int n1, n2;
		System.out.println("Dime los números y te digo si son amigos o no");
		n1 = sc.nextInt();
		n2 = sc.nextInt();

		System.out.println(LibreriaMetodos.sonAmigos(n1, n2)?"Estos números son amigos" : "Estos números no son amigos");
	}

	/**
	 * Método para saber si dos números son primos entre sí
	 * @param n1
	 * @param n2
	 */
	public static void procesoSonPrimos(Scanner sc) {
		int n1, n2;
		System.out.println("Dime los dos números y te diré si son primos entre sí");
		n1 = sc.nextInt();
		n2 = sc.nextInt();

		System.out.println(LibreriaMetodos.sonPrimos(n1, n2)?"Estos números son primos entre sí":
				"Estos números no son primos entre sí");

	}


	/**
	 * Metodo para saber el euler de un número
	 * @param n1
	 */
	public static void procesoEuler(Scanner sc) {

		int num1;
		System.out.println("Dime el número y te diré el euler de el");
		num1 = sc.nextInt();
		System.out.println(LibreriaMetodos.euler(num1));

	}

	/**
	 * Metodo para saber el maximo comun divisor de dos numeros
	 * @param n1
	 * @param n2
	 * @return
	 */
	public static void procesoMaxCD(Scanner sc) {
		int num1, num2;
		System.out.println("Dime los dos números y te diré el MCD");
		num1 = sc.nextInt();
		num2 = sc.nextInt();
		System.out.println(LibreriaMetodos.maxCD(num1, num2));


	}

	/**
	 * Metodo que calcula fibonacci
	 * @param n
	 * @return
	 */
	public static void procesoFibonacci(Scanner sc) {
		int n;
		System.out.println("Dime el número y te diré su fibonacci");
		n = sc.nextInt();
		System.out.println(LibreriaMetodos.fibonacci(n));
	}


	/***
	 * Metodo que calcula el maximo comun divisor de forma recursiva 
	 * Caso base: a=b entonces el mcd = a o b
	 * si a > b = a - b
	 * si b > a = b-a
	 */
	public static void procesoMcdRecursivo(Scanner sc) {
		int num1, num2;
		System.out.println("Dime los dos números y te diré su MCD de forma recursiva");
		num1 = sc.nextInt();
		num2 = sc.nextInt();

		System.out.println(LibreriaMetodos.mcdRecursivo(num1, num2));
	}

	/**
	 * Caso base: fib(1) = 1 y fib(0) = 1
	 * @param num1
	 * @return
	 */
	public static void procesoFibRecur (Scanner sc) {

		int n;
		System.out.println("Dime el número y te diré su fibonacci de forma recursiva");
		n = sc.nextInt();
		System.out.println(LibreriaMetodos.fibRecur(n));

	}

	/**
	 * Caso base 2^1 = num1
	 * @param num1
	 */

	public static void procesoPotRecur(Scanner sc) {
		double num1 , exp;
		System.out.println("Dime el número");
		num1 = sc.nextDouble();
		System.out.println("Dime el exponente");
		exp = sc.nextDouble();

		System.out.println(LibreriaMetodos.potRecur(num1, exp));
	}

	/**
	 * Método que calcula la suma hasta un número n de todos los fibonnaci anteriores a ese 
	 * número de forma recursiva
	 * @param num
	 * @return
	 */
	public static void procesoSumFib(Scanner sc) {
		int num;
		System.out.println("Dime el número y te haré la suma de la serie fibonacci "
				+ "de forma recursiva");
		num = sc.nextInt();

		System.out.println(LibreriaMetodos.sumFib(num));

	}

	//Método que dice que números son primos entre varios dados
	public static void procesoCuentaPrimos(Scanner sc) {
		int num1,  num2;
		System.out.println("Dime los dos números y te diré cuales son los primos entre esos dos");
		num1 = sc.nextInt();
		num2 = sc.nextInt();
		if (num1 <= 0 || num2 <= 0 || num2 < num1) {
			System.out.println("Número menor o igual que 0 o número 2 mayor que número 1");
		}else {
			while (num1 <= num2) {
				if (LibreriaMetodos.esPrimo(num1)) {
					System.out.println("El número: " + num1 + " es primo");
				}else {
					System.out.println("El número: " + num1 + " no es primo");
				}
				num1++;
			}
		}
	}
	
	public static void procesoCuentaPerfectos(Scanner sc) {
		int num1, num2;
		System.out.println("Dime los dos números y te diré cuales son los perfectos entre ellos");
		num1 = sc.nextInt();
		num2 = sc.nextInt();
		if (num1 <= 0 || num2 <= 0 || num2 < num1) {
			System.out.println("Algún número es menor o igual a 0 o el número 2 es mayor que el "
					+ "número 1");
		}else {
			while (num1 <= num2) {
				if (LibreriaMetodos.esPerfecto(num1)) {
					System.out.println("El número: " + num1 + " es perfecto");
				}else {
					System.out.println("El número: " + num1 + " no es perfecto");
				}
				num1++;
			}
		}
	}
	
	public static void procesoCuentaAmigos(Scanner sc) {
		int num1, num2;
		System.out.println("Dime los dos números y te diré cuales son los amigos comprendidos entre ellos");
		num1 = sc.nextInt();
		num2 = sc.nextInt();
		
		if (num1 <= 0 || num2 <= 0 || num2 < num1) {
			System.out.println("Algún número es menor o igual a 0 o el número 2 es mayor que el "
					+ "número 1");
		}else {
			
			for (int i = num1 ; i < num2; i++) {
				for (int j = i+1; j <= num2; j++) {
					if (LibreriaMetodos.sonAmigos(i, j)) {
						System.out.println("Los números: " + i + " y " + j + " son amigos");
					}
				}
			}
		}
	}
	
	
}
