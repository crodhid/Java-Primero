package prPracJamones;

public class CerdosIbericos extends Cerdos{

	private String tipo;

	public CerdosIbericos(String identificador, Granja g1, double pesoEnArrobas, char sexo, String tipos) {
		super(identificador, g1, pesoEnArrobas, sexo);
		this.tipo = tipos;
		super.setRaza("Ibérico " + tipo);
	}

	public String getTipos() {
		return tipo;
	}

	public void setTipos(String tipos) {
		this.tipo = tipos;
	}
	
	@Override
	public double calculaPrecio() {
		double total = 0;
		if (this.tipo.equalsIgnoreCase("cebo")) {
			total += 5;
		}else if (this.tipo.equalsIgnoreCase("Cebo campo")) {
			total += 10;
		}else if (this.tipo.equalsIgnoreCase("Recebo")) {
			total += 15;
		}else if (this.tipo.equalsIgnoreCase("Bellota") ) {
			total += 20;
		}
		
		return super.calculaPrecio() + total;
	}
	
	@Override
	public String toString() {
		return super.toString() + "\n\tTipo de ibérico: " + this.tipo;
	}
}
