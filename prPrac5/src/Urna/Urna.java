package Urna;

public class Urna {

	private int blancas, negras;

	public Urna(int blancas, int negras) {
		super();
		this.blancas = blancas;
		this.negras = negras;
	}

	public int getBlancas() {
		return blancas;
	}

	public void setBlancas(int blancas) {
		this.blancas = blancas;
	}

	public int getNegras() {
		return negras;
	}

	public void setNegras(int negras) {
		this.negras = negras;
	}
	
	
	
	//Metodo que sacabola
	public char sacaBola() {
		int random = (int) (Math.random()*2+1);
		char resultado;
		
		if (random == 1) {
			this.blancas--;
			resultado = 'b';
		}else {
			this.negras--;
			resultado = 'n';
		}
	
		return resultado;
	}
	
	public void meteBola(char color	) {
		if (color != 'b' || color != 'n') {
			System.out.println("Error color introducido erroneo, b : blanca, n : negra");
		}
		
		if (color == 'b') {
			this.blancas++;
		}else {
			this.negras++;
		}
	}
	
	public boolean quedanBolas() {
		if (this.blancas > 0 || this.negras > 0) {
			return true;
		}else {
			return false;
		}
	}
	
	public boolean quedaMasDeUnaBola() {
		if ((this.blancas + this.negras) > 1) {
			return true;
		}else {
			return false;
		}
	}
	
	private int totalBolas(){
		return this.blancas + this.negras;
	}

	@Override
	public String toString() {
		return "Urna [blancas=" + blancas + ", negras=" + negras + "]";
	}
	
	
	
}
