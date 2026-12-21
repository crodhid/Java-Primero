package prPracJamones;

public class MetodosClase {

	final static double arrobaAKilo = 11.339, kiloAArroba = 0.088;
	
	
	public static String desglose(double dinero) {
		int euros, centimos;

		if (dinero < 0) {
			return "No es una cantidad valida";
		}else {
			euros = (int) dinero;
			centimos = (int)((dinero - euros)*100);
			return euros + " euros y " + centimos + " centimos";
		}
	}

	public static double arrobaKilos(double arroba) {
		return arroba * arrobaAKilo;
	}
	
	public static double kilosAArroba(double kilos) {
		return kilos * arrobaAKilo;
	}
	
	public static double obtenPrecioKiloMediantePrecioArroba(double precioArroba) {
		return (precioArroba / arrobaAKilo);
	}
	
	public static double obtenPrecioArrobaMediantePrecioKilo(double precioKilo) {
		return (precioKilo * arrobaAKilo );
	}
	
}
