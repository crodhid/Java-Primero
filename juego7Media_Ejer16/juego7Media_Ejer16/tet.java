package juego7Media_Ejer16;

import java.util.Arrays;

public class tet {

	public static void main(String[] args) {
		
		boolean [][] array = new boolean	[4][10];
		
		for (int i = 0; i < array.length; i++) {
			Arrays.fill(array, true);
		}
		
		
		for (boolean[] bs : array) {
			System.out.println(bs);
		}
		
	}
}
