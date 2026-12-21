package prPrac2;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Ejercicio49v2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		char caracter;
		boolean estado = true;
		int hora, min, seg;

		Scanner sc = new Scanner(System.in);

		System.out.println("Deseas poner el reloj en hora (s/n)");
		caracter = sc.next().charAt(0);

		if (caracter =='s') {
			System.out.println("Dime la hora, minutos y segundos respectivamente");
			hora = sc.nextInt();
			min = sc.nextInt();
			seg = sc.nextInt();
		}else {
			hora = 0;
			min = 0;
			seg = 0;
		}

		DecimalFormat patron = new DecimalFormat("00");

		while (estado) {
			while (hora <= 23) {
				while (min <= 59) {
					while (seg <= 59) {
						//Thread.sleep(1000);
						System.out.println(patron.format(hora) + ":" + patron.format(min)+ ":" + patron.format(seg));
						seg++;
					}
					seg = 0;
					min++;
				}
				min = 0;
				hora++;
			}
			hora = 0;
			min = 0;
			seg = 0;
		}


	}

}
