package ejercicioJarra;

public class Testjarra {

	public static void main(String[] args) {
		
		Jarra j1 = new Jarra(7);
		Jarra j2 = new Jarra(4);
		
		j1.llenaJarra();
		System.out.println(j1 + " " + j2);
		j2.llenaCantidadJarraOtraJarra(j1);
		System.out.println(j1 + " " + j2);
		j2.vaciaJarra();
		System.out.println(j1 + " " + j2);
		j2.llenaCantidadJarraOtraJarra(j1);
		System.out.println(j1 + " " + j2);
		
	}
}
