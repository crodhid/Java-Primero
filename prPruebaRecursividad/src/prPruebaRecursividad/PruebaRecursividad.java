package prPruebaRecursividad;

public class PruebaRecursividad {

	public static long sumaDigitosNum(long n) {
		n = Math.abs(n);
		if (n < 10 ) {
			return n;
		}
		
		return sumaDigitosNum(n / 10) + sumaDigitosNum(n%10);
		
	}
	
	public static void main(String[] args) {
		System.out.println(sumaDigitosNum(-1234));
	}
	
}
