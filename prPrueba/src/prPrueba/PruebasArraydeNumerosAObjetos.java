package prPrueba;

import java.util.Arrays;

public class PruebasArraydeNumerosAObjetos {

	public static void main(String[] args) {

		int [] arrPrimitivo = {1,2,3,4,5,6,7,8,9};
		Integer [] arrInteger = new Integer [9];

		for (int fila = 0; fila < arrInteger.length; fila++) {
			arrInteger[fila] = Integer.valueOf(arrPrimitivo[fila]); //el valueof hace que pase de valor primitivo 
			//a objeto
		}

		
		System.out.println(Arrays.toString(arrPrimitivo));
		System.out.println(Arrays.toString(arrInteger));

	}
}
