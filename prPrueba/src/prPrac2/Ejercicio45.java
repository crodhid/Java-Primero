package prPrac2;

import java.util.Scanner;

public class Ejercicio45 {

	public static void main(String[] args) {
		
		double num,  resulInsu, resulSufi, resulBien, resulNot, resulSob;
		int contador = 0, insu = 0, sufi = 0, bien = 0, notable = 0, sobre = 0;
		
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Dime las notas que has sacado"
				+ "les haré la media y te diré que es, se acaba cuan"
				+ "do introduzcas 0");
		num = sc.nextDouble();
		
		while (num != 0) {
			if ((num >= 0) && (num < 5)) {
 				insu++;
			}else if ((num >= 5) && (num < 6)) {
				sufi++;
			}else if ((num >= 6) && (num < 7)) {
				bien++;
			}else if ((num >= 7) && (num < 9)) {
				notable++;
			}else if ((num >= 9) && (num <= 10)) {
				sobre++;
			}else {
				System.out.println("Nota inválida");
				contador--;
			}
			contador++;
			num = sc.nextDouble();
		}
		
		resulInsu = (insu / (double)contador) * 100;
		resulSufi = (sufi / (double)contador) * 100;
		resulBien = (bien / (double)contador) * 100;
		resulNot = (notable / (double)contador) * 100;
		resulSob = (sobre / (double)contador) * 100;
		
		if (resulInsu != 0) {
			System.out.println(resulInsu + "% de insuficientes");
		}
		if (resulSufi != 0) {
			System.out.println(resulSufi + "% de suficientes");
		}
		if (resulBien != 0) {
			System.out.println(resulBien + "% de bienes");
		}
		if (resulNot != 0) {
			System.out.println(resulNot + "% de notables");
		}
		if (resulSob != 0) {
			System.out.println(resulSob + "% de sobresalientes");
		}
	}
}
