package prExamenObjetos;

public class Utilidades {

	public static String formateaDuracion(int min) {
		if (min >= 60) {
			return (min / 60) + " horas " + ((min%60)!= 0? "y "+ min%60 + " minutos":"");
		}else {
			return min + "minutos";
		}
	}
	
	public static double calcularDescuento(double precioBase, double porcentajeDescuento) {
		return precioBase * (100 - porcentajeDescuento);
	}
	
	public static double convertirMoneda(double cantidadEuros, double tasaConversion) {
		return cantidadEuros * tasaConversion;
	}
}
