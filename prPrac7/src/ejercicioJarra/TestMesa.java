package ejercicioJarra;

public class TestMesa {

	public static void main(String[] args) {
		
		Jarra j1 = new Jarra(7);
		Jarra j2 = new Jarra(5);
		
		Mesa m1 = new Mesa(j1, j2);
		
		m1.llenaJarra(2);
		System.out.println(m1);
		
		m1.llenaDesdeOtraJarra(2);
		System.out.println(m1);
		
		m1.llenaJarra(2);
		System.out.println(m1);
		
		m1.llenaDesdeOtraJarra(2);
		System.out.println(m1);
		
		m1.vaciaJarra(1);
		System.out.println(m1);
		
		m1.llenaDesdeOtraJarra(2);
		System.out.println(m1);
		
		m1.llenaJarra(2);
		System.out.println(m1);
		
		m1.llenaDesdeOtraJarra(2);
		System.out.println(m1);
	}
}
