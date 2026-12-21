package prPrac11;

import java.util.*;


public class Inmobiliaria implements GestionInmobiliaria{
 
	private SortedSet<Propiedades> listaPropiedades;

	public Inmobiliaria() {
		
		listaPropiedades = new TreeSet<>();
				//(o1,o2)-> Double.compare(o1.getPrecio(), o2.getPrecio()));
				//Esta expresion de aqui me ordenaria mi lista con el precio
		
	}
	
	
	public Inmobiliaria(SortedSet<Propiedades> listaPropiedades) {
		this.listaPropiedades = new TreeSet<>(listaPropiedades);
	}

	public SortedSet<Propiedades> getListaPropiedades() {
		return listaPropiedades;
	}

	public void setListaPropiedades(SortedSet<Propiedades> listaPropiedades) {
		this.listaPropiedades = listaPropiedades;
	}

	//Método que añade la propiedad con add
	@Override
	public boolean añade(Propiedades ob) {
		return this.listaPropiedades.add(ob);
	}

	//Método que busca la propiedad por el código con un iterator
	@Override
	public Propiedades buscar(int cod) {
		if (listaPropiedades.isEmpty()) {
			return null;
		}
		
		Iterator<Propiedades> i = listaPropiedades.iterator();
		boolean encontrado = false;
		Propiedades p = null;
		
		while (i.hasNext() && encontrado == false) {
			p = i.next();
			if (Integer.parseInt(p.getCodigoProp()) == cod) {
				encontrado = true;
			}
		}
		
		if (encontrado) {
			return p;
		}else {
			return null;
		}
		
		
	}

	//Método que devuelve verdadero o falso si existe una propiedad, le introduces la propiedad ya creada
	@Override
	public boolean buscarSiExiste(Propiedades p) {
		//El contain mira directamente si existe o no el objeto
		return this.listaPropiedades.contains(p);
	}

	//Método que me borra la propiedad si existe el codigo
	@Override
	public boolean borraPropiedadCodigo(int cod) {
		Propiedades buscaSiExiste = buscar(cod);
		if (buscaSiExiste != null) {
			return listaPropiedades.remove(buscaSiExiste);
		}else {
			return false;
		}
	}

	//Método que me borra una propiedad comparando si ya existe directamente
	@Override
	public boolean borra(Propiedades p) {
		return listaPropiedades.remove(p);
	}
	
	//Método que me ordena las propiedades por precio , orden hecho con clase externa
	public List<Propiedades> getPropiedadesOrdenPrecio(){
		List<Propiedades> listaOrdenPrecio = new ArrayList<>(listaPropiedades);
		listaOrdenPrecio.sort(new OrdenaPropiedadesPrecio());
		return listaOrdenPrecio; 
	}
	
	
	@Override
	public String toString() {
		String cad = "Lista de las propiedades de la inmobiliaria: \n";
		for (Propiedades elem : listaPropiedades) {
			cad += elem.toString();
		}
		return cad;
	}
	
	public String getPropiedadesOrdenPrecioString() {
		String cad = "LISTA ORDENADA POR PRECIO";
		for (Propiedades elem : getPropiedadesOrdenPrecio()) {
			cad += "\n" + elem.getCodigoProp() + " - " + elem.getPrecio() + " - " + elem.getTipoProp();
		}
		
		return cad;
	}
	
}
