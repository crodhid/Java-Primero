package prPrac11;

import java.util.SortedSet;
import java.util.TreeSet;

public class Test {

	public static void main(String[] args) {
		
		Propiedades p1 = new Propiedades("23", "Es la mejor", "Calle marmoles", 70, 60000, TipoPropiedad.LOCAL);
		System.out.println(p1.toString());
		
		// -------------------------------------------------------
				// Crear varios objetos de tipo Propiedad
				// -------------------------------------------------------
				Vivienda v1 = new Vivienda(2, 4, TipoVivienda.DUPLEX, "12", "Buenas vistas, muy luminoso", 
						"C/ El duende ", 100, 240000);
				
				
				FincasRusticas f1 = new FincasRusticas(true, true, TipoTerreno.REGADIO, false, "1", 
						"Buen acceso, dispone de  rboles frutales", "Carretera N-331", 120000, 400000);
				
				
				
				System.out.println(p1);
				System.out.println(v1);
				System.out.println(f1);

		
				SortedSet<Propiedades> misPropiedades = new TreeSet();
				misPropiedades.add(p1);
				misPropiedades.add(v1);
				misPropiedades.add(f1);
				Inmobiliaria miInmobiliaria = new Inmobiliaria(misPropiedades);
				System.out.println(miInmobiliaria);
				
				System.out.println(miInmobiliaria.getPropiedadesOrdenPrecioString());
				
	}
}
