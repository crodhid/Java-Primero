package prPracAñoPasado;

public class MetodosDeClase {
	
	public static final double KMAMILLA=0.621371, MILLAAKM = 1.60934;

	public static double kmAMilla(double km) {
		return KMAMILLA * km;
	}
	
	public static double millaAKm(double milla) {
		return MILLAAKM * milla;
	}
	
	public static double costeCombustible(double km, double consumoPorKm, double precioCombustiblePorLitro) {
		return km * (consumoPorKm* precioCombustiblePorLitro);
	}
	
}
