package libreriaMetodos;

public class PruebaMetodos {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Comprobacion primo devuelve true si es primo false si no lo es
		System.out.println(LibreriaMetodos.esPrimo(13));

		//Comprobacion de factorial
		System.out.println(LibreriaMetodos.factorial(-8));


		//Comprobacion combinatorio
		System.out.println(LibreriaMetodos.combinatorio(5, 4));

		//Comprobacion de si un numero es perfecto o no
		System.out.println(LibreriaMetodos.esPerfecto(27));


		//Comprobacion de si dos numeros son amigos o no
		System.out.println(LibreriaMetodos.sonAmigos(220, 284));
		
		//Comprobacion de si dos números son primos entre si o no
		System.out.println(LibreriaMetodos.sonPrimos(20, 9));
		
		//Comprobacion de euler
		System.out.println(LibreriaMetodos.euler(6));
		
		//Comprobación del MCD de dos números
		System.out.println(LibreriaMetodos.maxCD(6, 18));
		
		//Comprobacion del MCD de forma recursiva
		System.out.println(LibreriaMetodos.mcdRecursivo(18, 8));
		
		System.out.println(LibreriaMetodos.fibRecur(6));
		
		//Prueba de potencias recursiva
		System.out.println(LibreriaMetodos.potRecur(2, -3));
		
		//Suma desde los fibonacci hasta llegar al numero
		System.out.println(LibreriaMetodos.sumFib(6));
		
		System.out.println(LibreriaMetodos.fibonacci(6));
	}
}
