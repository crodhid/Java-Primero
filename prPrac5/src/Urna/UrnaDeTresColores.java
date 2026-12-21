package Urna;

public class UrnaDeTresColores extends Urna{

	public int rojas;

	public UrnaDeTresColores(int blancas, int negras, int rojas) {
		super(blancas, negras);
		this.rojas = rojas;
	}
	
	
	
	public int getRojas() {
		return rojas;
	}



	public void setRojas(int rojas) {
		this.rojas = rojas;
	}


	//Saca una bola
	public char sacaBola() {
		if (Math.random()*3+1 == 1) {
			this.rojas--;
			return 'c';
		}else {
			return super.sacaBola();
		}
		
	}
	
//Mete una bola roja
	public void meteBola(char color) {
		if (color == 'c') {
			this.rojas++;
		}else {
			super.meteBola(color);
		}
	}
	
}
