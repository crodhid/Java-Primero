package prPracVinos;

public class MetodosClase {

	public static double hectolitroALitro(double hecto) {
		return hecto*100;
	}
	
	public static String desgloseDinero(double dinero) {
		int euro = (int)dinero;
		int centimos = (int) ((dinero - euro)*100);
		return euro +" euros y " + centimos + " centimos";
	}
	
	public static double convierteImpuestoHectolitrosALitro(double cantidad) {
		return cantidad/100;
	}
	
}
