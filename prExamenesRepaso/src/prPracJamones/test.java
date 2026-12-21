package prPracJamones;

public class test {

	public static void main(String[] args) {
		Granja g1 = new Granja("Los jamoneros Andaluces", true, 20);
		Cerdos c1 = new Cerdos("z98988", g1, 15, 'M');
		CerdosIbericos c2 = new CerdosIbericos("z121212", g1, 15, 'M', "Bellota");
		Jamon j1 = new Jamon(c2, 7, 15);
		
		System.out.println(c2.getTipos());
		
		System.out.println(j1);
	}
}
