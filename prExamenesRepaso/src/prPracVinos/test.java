package prPracVinos;

public class test {

	public static void main(String[] args) {
		Enólogo e1 = new Enólogo("Juan García", 29);
		Cosecha c1 = new Cosecha("Cortijo Los Juanes", "Mecanica", "Blanca");
		Vinos v1 = new Vinos("Los verdiales", "Blanco", c1, e1, 15, 9);
		
		System.out.println(v1.toString());
		
		Enólogo e2 = new Enólogo("María Gonzalez", 45);
		Cosecha c2 = new Cosecha("Finca la cordobesa", "Manual", "Negra");
		VinoGranReserva v2 = new VinoGranReserva("Los verdiales", "Blanco", c2, e2, 120, 18, "Montilla", "Barril", "36");
	
		System.out.println(v2);
	
	}
}
