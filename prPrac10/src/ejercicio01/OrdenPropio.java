package ejercicio01;

import java.util.Comparator;

public class OrdenPropio implements Comparator<Integer> {

	@Override
	public int compare(Integer o1, Integer o2) {
		// TODO Auto-generated method stub
		return o2.compareTo(o1); //devuelve 0 si son iguales, positivo si o2 es mayor y negativo si es menor
	}

}
