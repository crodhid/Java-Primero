package Coche;

public class TestCoche {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Coche c1 = new Coche("VW", "V1", (float)20000, (byte)30);
		
		System.out.println(c1.toString());
		
		c1.actualizarPrecioSinIva(50);
		System.out.println("---------");
		System.out.println(c1.toString());
		
		c1.consulta();
	}

}
