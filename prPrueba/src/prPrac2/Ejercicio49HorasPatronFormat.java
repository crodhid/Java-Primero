package prPrac2;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Scanner;

public class Ejercicio49HorasPatronFormat {

	public static void main(String[] args) throws InterruptedException {
		char caracter;
		boolean estado = false;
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
		
		while (estado != true) {
			System.out.println(patron.format(hora) + ":" + patron.format(min)+ ":" + patron.format(seg));
			seg++;
			Thread.sleep(100);
			if (seg == 60) {
				seg = 0;
				min++;
			}
			if (min == 60 ) {
				min = 0;
				hora++;
			}
			if (hora == 24 ) {
				hora = 0;
				min = 0;
				seg = 0;
			}
			
		}
		
	}
}
