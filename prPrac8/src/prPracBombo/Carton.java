package prPracBombo;

import java.util.Arrays;
import java.util.Random;

public class Carton {

	private int numAciertos;
	private int [] numeros;
	private final BomboBoolean b1;
	private int bolasIniciales;
	
	public Carton(BomboBoolean b1) {
		numAciertos = 0;
		this.b1 = b1;
		bolasIniciales = b1.getBolasIniciales();
		numeros = new int [15];
		rellenaCarton();
	}
	
	private void rellenaCarton() {
		int random = 0;
		int cont = 0;
		Random rd = new Random();
		do {
			random = rd.nextInt(1,bolasIniciales + 1);
			if (estaNum( random, cont-1) == false) {
				numeros[cont] = random;
				cont++;
			}
		} while (numeros.length > cont );
		
		Arrays.sort(numeros);
		
		
	}
	
	private boolean estaNum(int num, int pos) {
		boolean estaNumero = false;
		
		for (int i = 0; i < pos ; i++) {
			if (numeros[i] == num) {
				estaNumero = true;
			}
		}
		
		return estaNumero;
	}

	
	
	

	public int getNumAciertos() {
		return numAciertos;
	}

	public void setNumAciertos(int numAciertos) {
		this.numAciertos = numAciertos;
	}

	public int[] getNumeros() {
		return numeros;
	}

	public void setNumeros(int[] numeros) {
		this.numeros = numeros;
	}

	public int getBolasIniciales() {
		return bolasIniciales;
	}

	public void setBolasIniciales(int bolasIniciales) {
		this.bolasIniciales = bolasIniciales;
	}

	public BomboBoolean getB1() {
		return b1;
	}

	public boolean existeNumero(int n) {
		boolean estado = false;
		int cont = 0;
		do {
			if (numeros[cont] == n) {
				estado = true;
			}
			
		} while (estado == false && cont < numeros.length);
		return estado;
	}
	
	
	public boolean compruebaNumero(int n) {
		boolean estado = false;
		int cont = 0;
		do {
			if (numeros[cont] == n) {
				estado = true;
				this.numAciertos++;
			}
			
		} while (estado == false && cont < numeros.length);
		return estado;
	}
	
	public boolean quedanNumeros() {
		return this.numAciertos>=15;
	}
	
	@Override
	public String toString() {
		return "";
	}
	
}
