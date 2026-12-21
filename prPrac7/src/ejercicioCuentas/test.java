package ejercicioCuentas;

public class test {

	public static void main(String[] args) {
		
		Cuenta c1 = new Cuenta("12345", "Cristian", 1234, 500);
		
		Cajero caj1 = new Cajero(4, 4, 4, 4);
		
		caj1.sacar(c1, 1234, 430);
		System.out.println(c1.toString());
		System.out.println("-------------------");
		System.out.println(caj1);
	}
}
