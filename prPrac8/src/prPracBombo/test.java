package prPracBombo;

import java.util.Arrays;

public class test {

	public static void main(String[] args) {
		
		
		BomboBoolean b1 = new BomboBoolean(50);
		
		Carton c1 = new Carton(b1);
		
		System.out.println(Arrays.toString(c1.getNumeros()));
	}
}
