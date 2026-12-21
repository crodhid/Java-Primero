package Domicilio;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Direccion d1 = new Direccion("Antonio", "29222", 12);
		Edificio e1 = new Edificio(10, 3, 1000, d1);
		
		System.out.println(e1.toString());
	}
}
