package prPrac11;

import java.util.Comparator;

public class OrdenaPropiedadesPrecio implements Comparator<Propiedades> {

	@Override
	public int compare(Propiedades o1, Propiedades o2) {
		return Double.compare(o1.getPrecio(),o2.getPrecio());
	}

	
	
}
