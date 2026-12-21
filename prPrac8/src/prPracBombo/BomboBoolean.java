package prPracBombo;

import java.util.Arrays;

public class BomboBoolean {

	private boolean [] bolas;
	private int bolasIniciales;
	
	public BomboBoolean(int bolasIniciales) {
		this.bolasIniciales = bolasIniciales;
		bolas = new boolean [bolasIniciales];
		Arrays.fill(bolas, true);
	}

	public boolean[] getBolas() {
		return bolas;
	}

	public void setBolas(boolean[] bolas) {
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
		int posicion = 0, bolaSacada = 0;
		
		
		do {
			posicion = (int) (Math.random()*bolasIniciales);
			if (bolas[posicion] == true) {
				bolaSacada = posicion + 1;
				estado = true;
				bolas[posicion] = false;
			}else {
				estado = false;
			}
		} while (estado == false);
		return bolaSacada;
	}
	
	
}
