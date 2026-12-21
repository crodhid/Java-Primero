package prPracBombo;

public class BomboEnteros {

	private int [] bolas;
	private int bolasIniciales;
	public BomboEnteros(int bolasIniciales) {
		super();
		this.bolasIniciales = bolasIniciales;
		bolas = new int [bolasIniciales];
		for (int i = 1; i < bolas.length; i++) {
			bolas[i] = i;
		}
	}
	public int[] getBolas() {
		return bolas;
	}
	public void setBolas(int[] bolas) {
		this.bolas = bolas;
	}
	public int getBolasIniciales() {
		return bolasIniciales;
	}
	public void setBolasIniciales(int bolasIniciales) {
		this.bolasIniciales = bolasIniciales;
	}
	
	public int extraeBola() {
		boolean estado = false;
		int bolaSacada = 0;
		
		do {
			int posicionSacada = (int) (Math.random()*bolasIniciales);
				if (this.bolas[posicionSacada] == 0) {
					estado = false;
				}else {
					bolaSacada = this.bolas[posicionSacada];
					estado = true;
					this.bolas[posicionSacada] = 0;
				}
		} while (estado == false);
		return bolaSacada;
	}

}
