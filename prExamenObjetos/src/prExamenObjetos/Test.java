package prExamenObjetos;

public class Test {

	public static void main(String[] args) {
		
		Organizador or = new Organizador("B11122234", "Espectáculos del sur", true);
		System.out.println(or);
		
		Organizador or2 = new Organizador("A98765432", "Eventos Galadriel", false);
		System.out.println(or2);
		
		
		/*Lugar*/
		Lugar l1 = new Lugar("Teatro Cervantes de Málaga", 1134, 8000);	
		Lugar l2 = new Lugar("Teatro Real de Madrid", 1746, 12000);	
		Lugar l3 = new Lugar("Auditorio Edgar Neville Málaga", 391, 2500);	
		System.out.println(l1);
		System.out.println(l2);
		System.out.println(l3);
		
		
		/*Espectaculos*/
		System.out.println("--------------------------------");
		Concierto c1 = new Concierto("Rosalía", or, l1, 120, false);
		System.out.println(c1);
		
		System.out.println("-------------------------------------");
		ObraTeatro ob1 = new ObraTeatro("Los miserables", or, l1, 140, "Musical");
		System.out.println(ob1);
		
		System.out.println("-----------------------");
		Concierto c2 = new Concierto("Grandes del Góspel", or2, l2, 150, true);
		System.out.println(c2);
		
		System.out.println("------------------");
		ObraTeatro ob2 = new ObraTeatro("La función que sale mal", or2, l3, 110, "Comedia");
		System.out.println(ob2);
		
		/*Entradas*/
		System.out.println("----------------------------------------");
		Entrada e1 = new Entrada(981, c1, "Normal");
		System.out.println(e1);
		
		System.out.println("------------------------------");
		Entrada e2 = new Entrada(128, c2, "Reducida");
		System.out.println(e2);
		
		System.out.println("---------------------------");
		Entrada e3 = new Entrada(76, ob1, "VIP");
		System.out.println(e3);
		
		System.out.println("---------------------------");
		Entrada e4 = new Entrada(807, ob2, "VIP");
		System.out.println(e4);
		
		
		
		System.out.println(Utilidades.calcularDescuento(1000, 15));
		
	}
}
